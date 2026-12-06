package io.github.piotr_janczukowicz.gitlab.api.members;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(
        string = GitLabGroupMembersCreateUserId.Text.class,
        integer = GitLabGroupMembersCreateUserId.IntegerValue.class)
public sealed interface GitLabGroupMembersCreateUserId {

    static GitLabGroupMembersCreateUserId of(final long value) {
        return new IntegerValue(value);
    }

    static GitLabGroupMembersCreateUserId of(final String value) {
        return new Text(value);
    }

    record IntegerValue(@JsonValue long value) implements GitLabGroupMembersCreateUserId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }

    record Text(@JsonValue String value) implements GitLabGroupMembersCreateUserId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
