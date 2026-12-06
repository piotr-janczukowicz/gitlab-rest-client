package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupAndProjectMigrationByDirectTransferListEntitiesStatus {
    CREATED("created"),
    STARTED("started"),
    FINISHED("finished"),
    TIMEOUT("timeout"),
    FAILED("failed"),
    CANCELED("canceled");

    private static final EnumUtils.ValueIndex<GitLabGroupAndProjectMigrationByDirectTransferListEntitiesStatus>
            VALUE_INDEX = EnumUtils.index(
                    GitLabGroupAndProjectMigrationByDirectTransferListEntitiesStatus.class,
                    GitLabGroupAndProjectMigrationByDirectTransferListEntitiesStatus::value);

    private final String value;

    GitLabGroupAndProjectMigrationByDirectTransferListEntitiesStatus(final String value) {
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
    public static GitLabGroupAndProjectMigrationByDirectTransferListEntitiesStatus of(final String value) {
        return VALUE_INDEX.require(value, "group and project migration by direct transfer list entities status");
    }
}
