package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDuoAgentPlatformFlowsCreateWorkflowsEventType {
    PAUSE("pause"),
    RESUME("resume"),
    STOP("stop"),
    MESSAGE("message"),
    RESPONSE("response"),
    REQUIRE_INPUT("require_input");

    private static final EnumUtils.ValueIndex<GitLabDuoAgentPlatformFlowsCreateWorkflowsEventType> VALUE_INDEX =
            EnumUtils.index(
                    GitLabDuoAgentPlatformFlowsCreateWorkflowsEventType.class,
                    GitLabDuoAgentPlatformFlowsCreateWorkflowsEventType::value);

    private final String value;

    GitLabDuoAgentPlatformFlowsCreateWorkflowsEventType(final String value) {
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
    public static GitLabDuoAgentPlatformFlowsCreateWorkflowsEventType of(final String value) {
        return VALUE_INDEX.require(value, "duo agent platform flows create workflows event type");
    }
}
