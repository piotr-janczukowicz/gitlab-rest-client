package io.github.piotr_janczukowicz.gitlab.api.databasemigrations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkDatabase {
    MAIN("main");

    private static final EnumUtils.ValueIndex<GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkDatabase>
            VALUE_INDEX = EnumUtils.index(
                    GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkDatabase.class,
                    GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkDatabase::value);

    private final String value;

    GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkDatabase(final String value) {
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
    public static GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkDatabase of(final String value) {
        return VALUE_INDEX.require(value, "database migrations create clickhouse migrations mark database");
    }
}
