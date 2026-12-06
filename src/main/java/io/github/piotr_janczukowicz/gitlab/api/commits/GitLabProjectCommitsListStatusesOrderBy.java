package io.github.piotr_janczukowicz.gitlab.api.commits;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectCommitsListStatusesOrderBy {
    ID("id"),
    PIPELINE_ID("pipeline_id");

    private static final EnumUtils.ValueIndex<GitLabProjectCommitsListStatusesOrderBy> VALUE_INDEX = EnumUtils.index(
            GitLabProjectCommitsListStatusesOrderBy.class, GitLabProjectCommitsListStatusesOrderBy::value);

    private final String value;

    GitLabProjectCommitsListStatusesOrderBy(final String value) {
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
    public static GitLabProjectCommitsListStatusesOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "project commits list statuses order by");
    }
}
