package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectListAiAgentSessionsStatus {
    CREATED("created"),
    RUNNING("running"),
    FINISHED("finished"),
    FAILED("failed"),
    STOPPED("stopped");

    private static final EnumUtils.ValueIndex<GitLabProjectListAiAgentSessionsStatus> VALUE_INDEX = EnumUtils.index(
            GitLabProjectListAiAgentSessionsStatus.class, GitLabProjectListAiAgentSessionsStatus::value);

    private final String value;

    GitLabProjectListAiAgentSessionsStatus(final String value) {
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
    public static GitLabProjectListAiAgentSessionsStatus of(final String value) {
        return VALUE_INDEX.require(value, "project list ai agent sessions status");
    }
}
