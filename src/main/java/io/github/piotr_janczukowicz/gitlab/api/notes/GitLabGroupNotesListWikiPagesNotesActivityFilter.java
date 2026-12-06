package io.github.piotr_janczukowicz.gitlab.api.notes;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupNotesListWikiPagesNotesActivityFilter {
    ALL_NOTES("all_notes"),
    ONLY_COMMENTS("only_comments"),
    ONLY_ACTIVITY("only_activity");

    private static final EnumUtils.ValueIndex<GitLabGroupNotesListWikiPagesNotesActivityFilter> VALUE_INDEX =
            EnumUtils.index(
                    GitLabGroupNotesListWikiPagesNotesActivityFilter.class,
                    GitLabGroupNotesListWikiPagesNotesActivityFilter::value);

    private final String value;

    GitLabGroupNotesListWikiPagesNotesActivityFilter(final String value) {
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
    public static GitLabGroupNotesListWikiPagesNotesActivityFilter of(final String value) {
        return VALUE_INDEX.require(value, "group notes list wiki pages notes activity filter");
    }
}
