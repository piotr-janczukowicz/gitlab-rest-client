package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabBatchedMigrationListDatabase {
    CI("ci"),
    EMBEDDING("embedding"),
    GEO("geo"),
    MAIN("main"),
    MR_DIFF("mr_diff"),
    PM("pm"),
    SEC("sec");

    private static final EnumUtils.ValueIndex<GitLabBatchedMigrationListDatabase> VALUE_INDEX =
            EnumUtils.index(GitLabBatchedMigrationListDatabase.class, GitLabBatchedMigrationListDatabase::value);

    private final String value;

    GitLabBatchedMigrationListDatabase(final String value) {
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
    public static GitLabBatchedMigrationListDatabase of(final String value) {
        return VALUE_INDEX.require(value, "batched migration list database");
    }
}
