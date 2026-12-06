package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupAndProjectMigrationByDirectTransferListSort {
    ASC("asc"),
    DESC("desc");

    private static final EnumUtils.ValueIndex<GitLabGroupAndProjectMigrationByDirectTransferListSort> VALUE_INDEX =
            EnumUtils.index(
                    GitLabGroupAndProjectMigrationByDirectTransferListSort.class,
                    GitLabGroupAndProjectMigrationByDirectTransferListSort::value);

    private final String value;

    GitLabGroupAndProjectMigrationByDirectTransferListSort(final String value) {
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
    public static GitLabGroupAndProjectMigrationByDirectTransferListSort of(final String value) {
        return VALUE_INDEX.require(value, "group and project migration by direct transfer list sort");
    }
}
