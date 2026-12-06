package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@ValueUnion(
        string = GitLabInstanceMergeRequestsListApprovedByIds.Text.class,
        array = GitLabInstanceMergeRequestsListApprovedByIds.IntegerValues.class)
public sealed interface GitLabInstanceMergeRequestsListApprovedByIds {

    static GitLabInstanceMergeRequestsListApprovedByIds of(final String value) {
        return new Text(value);
    }

    static GitLabInstanceMergeRequestsListApprovedByIds of(final List<Long> values) {
        return new IntegerValues(values);
    }

    record Text(@JsonValue String value) implements GitLabInstanceMergeRequestsListApprovedByIds {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record IntegerValues(@JsonValue List<Long> values) implements GitLabInstanceMergeRequestsListApprovedByIds {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValues {
            values = ListUtils.copyOf(values, "values");
        }
    }
}
