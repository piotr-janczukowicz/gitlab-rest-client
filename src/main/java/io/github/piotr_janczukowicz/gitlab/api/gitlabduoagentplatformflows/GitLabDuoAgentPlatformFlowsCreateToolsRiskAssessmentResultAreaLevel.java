package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaLevel {
    LOW("low"),
    MEDIUM("medium"),
    HIGH("high"),
    CRITICAL("critical");

    private static final EnumUtils.ValueIndex<GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaLevel>
            VALUE_INDEX = EnumUtils.index(
                    GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaLevel.class,
                    GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaLevel::value);

    private final String value;

    GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaLevel(final String value) {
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
    public static GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaLevel of(final String value) {
        return VALUE_INDEX.require(value, "duo agent platform flows create tools risk assessment result area level");
    }
}
