package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDuoAgentPlatformFlowsCreateAgentWorkflowEnvironment {
    IDE("ide"),
    WEB("web"),
    CHAT_PARTIAL("chat_partial"),
    CHAT("chat"),
    AMBIENT("ambient"),
    EXTERNAL("external");

    private static final EnumUtils.ValueIndex<GitLabDuoAgentPlatformFlowsCreateAgentWorkflowEnvironment> VALUE_INDEX =
            EnumUtils.index(
                    GitLabDuoAgentPlatformFlowsCreateAgentWorkflowEnvironment.class,
                    GitLabDuoAgentPlatformFlowsCreateAgentWorkflowEnvironment::value);

    private final String value;

    GitLabDuoAgentPlatformFlowsCreateAgentWorkflowEnvironment(final String value) {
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
    public static GitLabDuoAgentPlatformFlowsCreateAgentWorkflowEnvironment of(final String value) {
        return VALUE_INDEX.require(value, "duo agent platform flows create agent workflow environment");
    }
}
