package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabUserContributedProjectsListOrderBy {
    ID("id"),
    NAME("name"),
    PATH("path"),
    CREATED_AT("created_at"),
    UPDATED_AT("updated_at"),
    LAST_ACTIVITY_AT("last_activity_at"),
    SIMILARITY("similarity"),
    STAR_COUNT("star_count"),
    STORAGE_SIZE("storage_size"),
    REPOSITORY_SIZE("repository_size"),
    WIKI_SIZE("wiki_size"),
    PACKAGES_SIZE("packages_size");

    private static final EnumUtils.ValueIndex<GitLabUserContributedProjectsListOrderBy> VALUE_INDEX = EnumUtils.index(
            GitLabUserContributedProjectsListOrderBy.class, GitLabUserContributedProjectsListOrderBy::value);

    private final String value;

    GitLabUserContributedProjectsListOrderBy(final String value) {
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
    public static GitLabUserContributedProjectsListOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "user contributed projects list order by");
    }
}
