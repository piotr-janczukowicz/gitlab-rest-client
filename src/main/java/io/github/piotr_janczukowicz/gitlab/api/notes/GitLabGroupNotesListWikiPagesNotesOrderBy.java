package io.github.piotr_janczukowicz.gitlab.api.notes;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupNotesListWikiPagesNotesOrderBy {
    CREATED_AT("created_at"),
    UPDATED_AT("updated_at");

    private static final EnumUtils.ValueIndex<GitLabGroupNotesListWikiPagesNotesOrderBy> VALUE_INDEX = EnumUtils.index(
            GitLabGroupNotesListWikiPagesNotesOrderBy.class, GitLabGroupNotesListWikiPagesNotesOrderBy::value);

    private final String value;

    GitLabGroupNotesListWikiPagesNotesOrderBy(final String value) {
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
    public static GitLabGroupNotesListWikiPagesNotesOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "group notes list wiki pages notes order by");
    }
}
