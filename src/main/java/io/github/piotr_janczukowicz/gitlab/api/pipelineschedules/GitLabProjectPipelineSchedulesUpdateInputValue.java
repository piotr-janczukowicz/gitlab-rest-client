package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.math.BigDecimal;
import java.util.List;

@ValueUnion(
        string = GitLabProjectPipelineSchedulesUpdateInputValue.Text.class,
        number = GitLabProjectPipelineSchedulesUpdateInputValue.DecimalValue.class,
        flag = GitLabProjectPipelineSchedulesUpdateInputValue.Flag.class,
        array = GitLabProjectPipelineSchedulesUpdateInputValue.Values.class)
public sealed interface GitLabProjectPipelineSchedulesUpdateInputValue {

    static GitLabProjectPipelineSchedulesUpdateInputValue of(final String value) {
        return new Text(value);
    }

    static GitLabProjectPipelineSchedulesUpdateInputValue of(final List<Object> values) {
        return new Values(values);
    }

    static GitLabProjectPipelineSchedulesUpdateInputValue of(final BigDecimal value) {
        return new DecimalValue(value);
    }

    static GitLabProjectPipelineSchedulesUpdateInputValue of(final boolean value) {
        return new Flag(value);
    }

    record Text(@JsonValue String value) implements GitLabProjectPipelineSchedulesUpdateInputValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record Values(@JsonValue List<Object> values) implements GitLabProjectPipelineSchedulesUpdateInputValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Values {
            values = ListUtils.deepCopy(requireNonNull(values, "values"));
        }
    }

    record DecimalValue(@JsonValue BigDecimal value) implements GitLabProjectPipelineSchedulesUpdateInputValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public DecimalValue {
            requireNonNull(value, "value");
        }
    }

    record Flag(@JsonValue boolean value) implements GitLabProjectPipelineSchedulesUpdateInputValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Flag {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}
