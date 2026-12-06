package io.github.piotr_janczukowicz.gitlab.api.search;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectSearchListScope {
    ISSUES("issues"),
    WORK_ITEMS("work_items"),
    MERGE_REQUESTS("merge_requests"),
    MILESTONES("milestones"),
    NOTES("notes"),
    WIKI_BLOBS("wiki_blobs"),
    COMMITS("commits"),
    BLOBS("blobs"),
    USERS("users");

    private static final EnumUtils.ValueIndex<GitLabProjectSearchListScope> VALUE_INDEX =
            EnumUtils.index(GitLabProjectSearchListScope.class, GitLabProjectSearchListScope::value);

    private final String value;

    GitLabProjectSearchListScope(final String value) {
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
    public static GitLabProjectSearchListScope of(final String value) {
        return VALUE_INDEX.require(value, "project search list scope");
    }
}
