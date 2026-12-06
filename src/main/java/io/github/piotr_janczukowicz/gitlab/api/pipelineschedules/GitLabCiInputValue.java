package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import java.math.BigDecimal;
import java.util.List;

@ValueUnion(
        string = GitLabCiInputValue.Text.class,
        number = GitLabCiInputValue.DecimalValue.class,
        flag = GitLabCiInputValue.Flag.class,
        array = GitLabCiInputValue.Values.class,
        unknown = GitLabCiInputValueUnknown.class)
public sealed interface GitLabCiInputValue
        permits GitLabCiInputValue.Text,
                GitLabCiInputValue.Values,
                GitLabCiInputValue.DecimalValue,
                GitLabCiInputValue.Flag,
                GitLabCiInputValueUnknown {

    static GitLabCiInputValue of(final String value) {
        return new Text(value);
    }

    static GitLabCiInputValue of(final List<Object> values) {
        return new Values(values);
    }

    static GitLabCiInputValue of(final BigDecimal value) {
        return new DecimalValue(value);
    }

    static GitLabCiInputValue of(final boolean value) {
        return new Flag(value);
    }

    record Text(@JsonValue String value) implements GitLabCiInputValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record Values(@JsonValue List<Object> values) implements GitLabCiInputValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Values {
            requireNonNull(values, "values");
        }
    }

    record DecimalValue(@JsonValue BigDecimal value) implements GitLabCiInputValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public DecimalValue {
            requireNonNull(value, "value");
        }
    }

    record Flag(@JsonValue boolean value) implements GitLabCiInputValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Flag {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}
