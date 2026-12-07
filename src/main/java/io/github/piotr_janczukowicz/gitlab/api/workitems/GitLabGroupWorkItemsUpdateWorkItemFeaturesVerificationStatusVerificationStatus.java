package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus {
    PASSED("passed"),
    FAILED("failed");

    private static final EnumUtils.ValueIndex<
                    GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus>
            VALUE_INDEX = EnumUtils.index(
                    GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus.class,
                    GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus::value);

    private final String value;

    GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus(final String value) {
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
    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus of(
            final String value) {
        return VALUE_INDEX.require(
                value, "group work items update work item features verification status verification status");
    }
}
