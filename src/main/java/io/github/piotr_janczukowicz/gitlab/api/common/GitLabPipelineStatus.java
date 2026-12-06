package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabPipelineStatus {
    CREATED("created"),
    WAITING_FOR_RESOURCE("waiting_for_resource"),
    PREPARING("preparing"),
    WAITING_FOR_CALLBACK("waiting_for_callback"),
    PENDING("pending"),
    RUNNING("running"),
    SUCCESS("success"),
    FAILED("failed"),
    CANCELING("canceling"),
    CANCELED("canceled"),
    SKIPPED("skipped"),
    MANUAL("manual"),
    SCHEDULED("scheduled"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabPipelineStatus> VALUE_INDEX =
            EnumUtils.index(GitLabPipelineStatus.class, GitLabPipelineStatus::value);

    private final String value;

    GitLabPipelineStatus(final String value) {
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
    public static GitLabPipelineStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
