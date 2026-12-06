package io.github.piotr_janczukowicz.gitlab.api.search;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceSearchListScope {
    WIKI_BLOBS("wiki_blobs"),
    BLOBS("blobs"),
    COMMITS("commits"),
    NOTES("notes"),
    PROJECTS("projects"),
    GROUPS("groups"),
    ISSUES("issues"),
    WORK_ITEMS("work_items"),
    MERGE_REQUESTS("merge_requests"),
    MILESTONES("milestones"),
    SNIPPET_TITLES("snippet_titles"),
    USERS("users");

    private static final EnumUtils.ValueIndex<GitLabInstanceSearchListScope> VALUE_INDEX =
            EnumUtils.index(GitLabInstanceSearchListScope.class, GitLabInstanceSearchListScope::value);

    private final String value;

    GitLabInstanceSearchListScope(final String value) {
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
    public static GitLabInstanceSearchListScope of(final String value) {
        return VALUE_INDEX.require(value, "instance search list scope");
    }
}
