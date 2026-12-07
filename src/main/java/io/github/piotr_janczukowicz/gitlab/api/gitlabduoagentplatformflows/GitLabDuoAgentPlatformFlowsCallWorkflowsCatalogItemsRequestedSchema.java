package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchema {
    N_1(1),
    N_2(2);

    private static final EnumUtils.ValueIndex<GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchema>
            VALUE_INDEX = EnumUtils.index(
                    GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchema.class,
                    constant -> String.valueOf(constant.value));

    private final int value;

    GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchema(final int value) {
        this.value = value;
    }

    @JsonValue
    public int value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchema of(final int value) {
        return VALUE_INDEX.require(
                String.valueOf(value), "duo agent platform flows call workflows catalog items requested schema");
    }
}
