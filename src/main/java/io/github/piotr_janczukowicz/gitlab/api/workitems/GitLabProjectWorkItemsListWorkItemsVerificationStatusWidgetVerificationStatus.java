package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus {
    PASSED("passed"),
    FAILED("failed"),
    MISSING("missing");

    private static final EnumUtils.ValueIndex<
                    GitLabProjectWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus>
            VALUE_INDEX = EnumUtils.index(
                    GitLabProjectWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus.class,
                    GitLabProjectWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus::value);

    private final String value;

    GitLabProjectWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus(final String value) {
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
    public static GitLabProjectWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus of(final String value) {
        return VALUE_INDEX.require(
                value, "project work items list work items verification status widget verification status");
    }
}
