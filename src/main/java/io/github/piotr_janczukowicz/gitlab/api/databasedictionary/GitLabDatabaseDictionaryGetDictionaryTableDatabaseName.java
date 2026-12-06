package io.github.piotr_janczukowicz.gitlab.api.databasedictionary;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDatabaseDictionaryGetDictionaryTableDatabaseName {
    MAIN("main"),
    CI("ci");

    private static final EnumUtils.ValueIndex<GitLabDatabaseDictionaryGetDictionaryTableDatabaseName> VALUE_INDEX =
            EnumUtils.index(
                    GitLabDatabaseDictionaryGetDictionaryTableDatabaseName.class,
                    GitLabDatabaseDictionaryGetDictionaryTableDatabaseName::value);

    private final String value;

    GitLabDatabaseDictionaryGetDictionaryTableDatabaseName(final String value) {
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
    public static GitLabDatabaseDictionaryGetDictionaryTableDatabaseName of(final String value) {
        return VALUE_INDEX.require(value, "database dictionary get dictionary table database name");
    }
}
