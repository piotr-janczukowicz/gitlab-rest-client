package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@ValueUnion(
        string = GitLabProjectMergeRequestsListApprovedByIds.Text.class,
        array = GitLabProjectMergeRequestsListApprovedByIds.IntegerValues.class)
public sealed interface GitLabProjectMergeRequestsListApprovedByIds {

    static GitLabProjectMergeRequestsListApprovedByIds of(final String value) {
        return new Text(value);
    }

    static GitLabProjectMergeRequestsListApprovedByIds of(final List<Long> values) {
        return new IntegerValues(values);
    }

    record Text(@JsonValue String value) implements GitLabProjectMergeRequestsListApprovedByIds {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record IntegerValues(@JsonValue List<Long> values) implements GitLabProjectMergeRequestsListApprovedByIds {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValues {
            values = ListUtils.copyOf(values, "values");
        }
    }
}
