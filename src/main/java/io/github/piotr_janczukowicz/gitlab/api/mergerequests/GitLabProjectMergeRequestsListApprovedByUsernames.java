package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@ValueUnion(
        string = GitLabProjectMergeRequestsListApprovedByUsernames.Text.class,
        array = GitLabProjectMergeRequestsListApprovedByUsernames.Texts.class)
public sealed interface GitLabProjectMergeRequestsListApprovedByUsernames {

    static GitLabProjectMergeRequestsListApprovedByUsernames of(final String value) {
        return new Text(value);
    }

    static GitLabProjectMergeRequestsListApprovedByUsernames of(final List<String> values) {
        return new Texts(values);
    }

    List<String> values();

    record Text(@JsonValue String value) implements GitLabProjectMergeRequestsListApprovedByUsernames {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }

        @Override
        public List<String> values() {
            return List.of(value);
        }
    }

    record Texts(@JsonValue List<String> values) implements GitLabProjectMergeRequestsListApprovedByUsernames {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Texts {
            values = ListUtils.copyOf(values, "values");
        }
    }
}
