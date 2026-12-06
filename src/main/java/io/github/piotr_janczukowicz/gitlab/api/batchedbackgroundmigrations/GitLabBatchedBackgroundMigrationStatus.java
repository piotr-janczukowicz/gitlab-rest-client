package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabBatchedBackgroundMigrationStatus {
    PAUSED("paused"),
    ACTIVE("active"),
    FINISHED("finished"),
    FAILED("failed"),
    FINALIZING("finalizing"),
    FINALIZED("finalized"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabBatchedBackgroundMigrationStatus> VALUE_INDEX = EnumUtils.index(
            GitLabBatchedBackgroundMigrationStatus.class, GitLabBatchedBackgroundMigrationStatus::value);

    private final String value;

    GitLabBatchedBackgroundMigrationStatus(final String value) {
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
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitLabBatchedBackgroundMigrationStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
