package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(
        string = GitLabAdminModelRecordIdentifier.Text.class,
        integer = GitLabAdminModelRecordIdentifier.IntegerValue.class,
        unknown = GitLabAdminModelRecordIdentifierUnknown.class)
public sealed interface GitLabAdminModelRecordIdentifier
        permits GitLabAdminModelRecordIdentifier.Text,
                GitLabAdminModelRecordIdentifier.IntegerValue,
                GitLabAdminModelRecordIdentifierUnknown {

    static GitLabAdminModelRecordIdentifier of(final String value) {
        return new Text(value);
    }

    static GitLabAdminModelRecordIdentifier of(final long value) {
        return new IntegerValue(value);
    }

    record Text(@JsonValue String value) implements GitLabAdminModelRecordIdentifier {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record IntegerValue(@JsonValue long value) implements GitLabAdminModelRecordIdentifier {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}
