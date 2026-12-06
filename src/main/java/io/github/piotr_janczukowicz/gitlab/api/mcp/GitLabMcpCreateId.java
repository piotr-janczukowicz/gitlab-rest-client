package io.github.piotr_janczukowicz.gitlab.api.mcp;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(string = GitLabMcpCreateId.Text.class, integer = GitLabMcpCreateId.IntegerValue.class)
public sealed interface GitLabMcpCreateId {

    static GitLabMcpCreateId of(final long value) {
        return new IntegerValue(value);
    }

    static GitLabMcpCreateId of(final String value) {
        return new Text(value);
    }

    record IntegerValue(@JsonValue long value) implements GitLabMcpCreateId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }

    record Text(@JsonValue String value) implements GitLabMcpCreateId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
