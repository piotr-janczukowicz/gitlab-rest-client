package io.github.piotr_janczukowicz.gitlab.api.databasedictionary;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDatabaseDictionaryListTableSize {
    SMALL("small"),
    MEDIUM("medium"),
    LARGE("large"),
    OVER_LIMIT("over_limit");

    private static final EnumUtils.ValueIndex<GitLabDatabaseDictionaryListTableSize> VALUE_INDEX =
            EnumUtils.index(GitLabDatabaseDictionaryListTableSize.class, GitLabDatabaseDictionaryListTableSize::value);

    private final String value;

    GitLabDatabaseDictionaryListTableSize(final String value) {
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
    public static GitLabDatabaseDictionaryListTableSize of(final String value) {
        return VALUE_INDEX.require(value, "database dictionary list table size");
    }
}
