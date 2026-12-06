package io.github.piotr_janczukowicz.gitlab.api.notes;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectNotesListSnippetsNotesSort {
    ASC("asc"),
    DESC("desc");

    private static final EnumUtils.ValueIndex<GitLabProjectNotesListSnippetsNotesSort> VALUE_INDEX = EnumUtils.index(
            GitLabProjectNotesListSnippetsNotesSort.class, GitLabProjectNotesListSnippetsNotesSort::value);

    private final String value;

    GitLabProjectNotesListSnippetsNotesSort(final String value) {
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
    public static GitLabProjectNotesListSnippetsNotesSort of(final String value) {
        return VALUE_INDEX.require(value, "project notes list snippets notes sort");
    }
}
