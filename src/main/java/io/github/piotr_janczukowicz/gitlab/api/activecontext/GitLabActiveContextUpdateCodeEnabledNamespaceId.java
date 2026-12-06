package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(
        string = GitLabActiveContextUpdateCodeEnabledNamespaceId.Text.class,
        integer = GitLabActiveContextUpdateCodeEnabledNamespaceId.IntegerValue.class)
public sealed interface GitLabActiveContextUpdateCodeEnabledNamespaceId {

    static GitLabActiveContextUpdateCodeEnabledNamespaceId of(final String value) {
        return new Text(value);
    }

    static GitLabActiveContextUpdateCodeEnabledNamespaceId of(final long value) {
        return new IntegerValue(value);
    }

    record Text(@JsonValue String value) implements GitLabActiveContextUpdateCodeEnabledNamespaceId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record IntegerValue(@JsonValue long value) implements GitLabActiveContextUpdateCodeEnabledNamespaceId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}
