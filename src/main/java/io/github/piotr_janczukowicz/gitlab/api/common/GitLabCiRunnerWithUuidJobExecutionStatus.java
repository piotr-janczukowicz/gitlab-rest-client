package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCiRunnerWithUuidJobExecutionStatus {
    ACTIVE("active"),
    IDLE("idle"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCiRunnerWithUuidJobExecutionStatus> VALUE_INDEX = EnumUtils.index(
            GitLabCiRunnerWithUuidJobExecutionStatus.class, GitLabCiRunnerWithUuidJobExecutionStatus::value);

    private final String value;

    GitLabCiRunnerWithUuidJobExecutionStatus(final String value) {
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
    public static GitLabCiRunnerWithUuidJobExecutionStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
