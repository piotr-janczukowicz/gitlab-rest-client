package io.github.piotr_janczukowicz.gitlab.api.epicissues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(
        string = GitLabGroupEpicIssuesUpdateMoveBeforeId.Text.class,
        integer = GitLabGroupEpicIssuesUpdateMoveBeforeId.IntegerValue.class)
public sealed interface GitLabGroupEpicIssuesUpdateMoveBeforeId {

    static GitLabGroupEpicIssuesUpdateMoveBeforeId of(final long value) {
        return new IntegerValue(value);
    }

    static GitLabGroupEpicIssuesUpdateMoveBeforeId of(final String value) {
        return new Text(value);
    }

    record IntegerValue(@JsonValue long value) implements GitLabGroupEpicIssuesUpdateMoveBeforeId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }

    record Text(@JsonValue String value) implements GitLabGroupEpicIssuesUpdateMoveBeforeId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
