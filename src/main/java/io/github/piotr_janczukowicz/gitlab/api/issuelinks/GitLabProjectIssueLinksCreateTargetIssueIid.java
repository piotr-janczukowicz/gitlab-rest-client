package io.github.piotr_janczukowicz.gitlab.api.issuelinks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(
        string = GitLabProjectIssueLinksCreateTargetIssueIid.Text.class,
        integer = GitLabProjectIssueLinksCreateTargetIssueIid.IntegerValue.class)
public sealed interface GitLabProjectIssueLinksCreateTargetIssueIid {

    static GitLabProjectIssueLinksCreateTargetIssueIid of(final String value) {
        return new Text(value);
    }

    static GitLabProjectIssueLinksCreateTargetIssueIid of(final long value) {
        return new IntegerValue(value);
    }

    record Text(@JsonValue String value) implements GitLabProjectIssueLinksCreateTargetIssueIid {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record IntegerValue(@JsonValue long value) implements GitLabProjectIssueLinksCreateTargetIssueIid {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}
