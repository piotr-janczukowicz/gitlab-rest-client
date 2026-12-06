package io.github.piotr_janczukowicz.gitlab.api.deployments;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDeploymentWriteStatus {
    RUNNING("running"),
    SUCCESS("success"),
    FAILED("failed"),
    CANCELED("canceled");

    private static final EnumUtils.ValueIndex<GitLabDeploymentWriteStatus> VALUE_INDEX =
            EnumUtils.index(GitLabDeploymentWriteStatus.class, GitLabDeploymentWriteStatus::value);

    private final String value;

    GitLabDeploymentWriteStatus(final String value) {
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
    public static GitLabDeploymentWriteStatus of(final String value) {
        return VALUE_INDEX.require(value, "deployment write status");
    }
}
