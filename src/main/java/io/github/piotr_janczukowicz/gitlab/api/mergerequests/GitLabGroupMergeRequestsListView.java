package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupMergeRequestsListView {
    SIMPLE("simple");

    private static final EnumUtils.ValueIndex<GitLabGroupMergeRequestsListView> VALUE_INDEX =
            EnumUtils.index(GitLabGroupMergeRequestsListView.class, GitLabGroupMergeRequestsListView::value);

    private final String value;

    GitLabGroupMergeRequestsListView(final String value) {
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
    public static GitLabGroupMergeRequestsListView of(final String value) {
        return VALUE_INDEX.require(value, "group merge requests list view");
    }
}
