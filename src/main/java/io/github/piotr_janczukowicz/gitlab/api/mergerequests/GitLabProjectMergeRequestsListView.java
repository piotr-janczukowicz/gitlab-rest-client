package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectMergeRequestsListView {
    SIMPLE("simple");

    private static final EnumUtils.ValueIndex<GitLabProjectMergeRequestsListView> VALUE_INDEX =
            EnumUtils.index(GitLabProjectMergeRequestsListView.class, GitLabProjectMergeRequestsListView::value);

    private final String value;

    GitLabProjectMergeRequestsListView(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitLabProjectMergeRequestsListView of(final String value) {
        return VALUE_INDEX.require(value, "project merge requests list view");
    }
}
