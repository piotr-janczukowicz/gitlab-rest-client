package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDeploymentStatus {
    CREATED("created"),
    RUNNING("running"),
    SUCCESS("success"),
    FAILED("failed"),
    CANCELED("canceled"),
    SKIPPED("skipped"),
    BLOCKED("blocked"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabDeploymentStatus> VALUE_INDEX =
            EnumUtils.index(GitLabDeploymentStatus.class, GitLabDeploymentStatus::value);

    private final String value;

    GitLabDeploymentStatus(final String value) {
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
    public static GitLabDeploymentStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
