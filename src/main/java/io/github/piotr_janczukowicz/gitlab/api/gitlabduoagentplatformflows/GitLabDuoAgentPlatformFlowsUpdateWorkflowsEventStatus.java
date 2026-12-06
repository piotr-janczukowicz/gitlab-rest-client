package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventStatus {
    QUEUED("queued"),
    DELIVERED("delivered");

    private static final EnumUtils.ValueIndex<GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventStatus> VALUE_INDEX =
            EnumUtils.index(
                    GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventStatus.class,
                    GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventStatus::value);

    private final String value;

    GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventStatus(final String value) {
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
    public static GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventStatus of(final String value) {
        return VALUE_INDEX.require(value, "duo agent platform flows update workflows event status");
    }
}
