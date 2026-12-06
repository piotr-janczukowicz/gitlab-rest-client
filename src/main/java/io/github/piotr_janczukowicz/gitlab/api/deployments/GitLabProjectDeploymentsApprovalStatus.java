package io.github.piotr_janczukowicz.gitlab.api.deployments;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectDeploymentsApprovalStatus {
    APPROVED("approved"),
    REJECTED("rejected");

    private static final EnumUtils.ValueIndex<GitLabProjectDeploymentsApprovalStatus> VALUE_INDEX = EnumUtils.index(
            GitLabProjectDeploymentsApprovalStatus.class, GitLabProjectDeploymentsApprovalStatus::value);

    private final String value;

    GitLabProjectDeploymentsApprovalStatus(final String value) {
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
    public static GitLabProjectDeploymentsApprovalStatus of(final String value) {
        return VALUE_INDEX.require(value, "project deployments approval status");
    }
}
