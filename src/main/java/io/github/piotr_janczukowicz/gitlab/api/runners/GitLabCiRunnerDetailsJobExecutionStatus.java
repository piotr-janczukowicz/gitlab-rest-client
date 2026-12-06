package io.github.piotr_janczukowicz.gitlab.api.runners;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCiRunnerDetailsJobExecutionStatus {
    ACTIVE("active"),
    IDLE("idle"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCiRunnerDetailsJobExecutionStatus> VALUE_INDEX = EnumUtils.index(
            GitLabCiRunnerDetailsJobExecutionStatus.class, GitLabCiRunnerDetailsJobExecutionStatus::value);

    private final String value;

    GitLabCiRunnerDetailsJobExecutionStatus(final String value) {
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
    public static GitLabCiRunnerDetailsJobExecutionStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
