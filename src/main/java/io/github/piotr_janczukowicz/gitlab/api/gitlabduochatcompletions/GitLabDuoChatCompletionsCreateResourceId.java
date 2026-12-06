package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(
        string = GitLabDuoChatCompletionsCreateResourceId.Text.class,
        integer = GitLabDuoChatCompletionsCreateResourceId.IntegerValue.class)
public sealed interface GitLabDuoChatCompletionsCreateResourceId {

    static GitLabDuoChatCompletionsCreateResourceId of(final String value) {
        return new Text(value);
    }

    static GitLabDuoChatCompletionsCreateResourceId of(final long value) {
        return new IntegerValue(value);
    }

    record Text(@JsonValue String value) implements GitLabDuoChatCompletionsCreateResourceId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record IntegerValue(@JsonValue long value) implements GitLabDuoChatCompletionsCreateResourceId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}
