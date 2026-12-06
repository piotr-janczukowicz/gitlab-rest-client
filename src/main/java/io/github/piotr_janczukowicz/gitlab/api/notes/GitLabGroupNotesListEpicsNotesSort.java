package io.github.piotr_janczukowicz.gitlab.api.notes;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupNotesListEpicsNotesSort {
    ASC("asc"),
    DESC("desc");

    private static final EnumUtils.ValueIndex<GitLabGroupNotesListEpicsNotesSort> VALUE_INDEX =
            EnumUtils.index(GitLabGroupNotesListEpicsNotesSort.class, GitLabGroupNotesListEpicsNotesSort::value);

    private final String value;

    GitLabGroupNotesListEpicsNotesSort(final String value) {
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
    public static GitLabGroupNotesListEpicsNotesSort of(final String value) {
        return VALUE_INDEX.require(value, "group notes list epics notes sort");
    }
}
