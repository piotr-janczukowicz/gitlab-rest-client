package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectMergeRequestsCreateStatusCheckResponseStatus {
    PASSED("passed"),
    FAILED("failed"),
    PENDING("pending");

    private static final EnumUtils.ValueIndex<GitLabProjectMergeRequestsCreateStatusCheckResponseStatus> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectMergeRequestsCreateStatusCheckResponseStatus.class,
                    GitLabProjectMergeRequestsCreateStatusCheckResponseStatus::value);

    private final String value;

    GitLabProjectMergeRequestsCreateStatusCheckResponseStatus(final String value) {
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
    public static GitLabProjectMergeRequestsCreateStatusCheckResponseStatus of(final String value) {
        return VALUE_INDEX.require(value, "project merge requests create status check response status");
    }
}
