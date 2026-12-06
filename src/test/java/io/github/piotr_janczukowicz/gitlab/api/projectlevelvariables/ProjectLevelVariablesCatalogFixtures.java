package io.github.piotr_janczukowicz.gitlab.api.projectlevelvariables;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;

public final class ProjectLevelVariablesCatalogFixtures {

    private ProjectLevelVariablesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectLevelVariablesCreatePayload projectLevelVariablesCreatePayload() {
        return GitLabProjectLevelVariablesCreatePayloadBuilder.builder()
                .key("key")
                .value("value")
                .isProtected(true)
                .masked(true)
                .maskedAndHidden(true)
                .raw(true)
                .variableType(GitLabVariableType.ENV_VAR)
                .environmentScope("environment_scope")
                .description("description")
                .build();
    }

    public static GitLabProjectLevelVariablesDeleteFilter projectLevelVariablesDeleteFilter() {
        return GitLabProjectLevelVariablesDeleteFilterBuilder.builder()
                .filterEnvironmentScope("filter[environment_scope]")
                .build();
    }

    public static GitLabProjectLevelVariablesGetFilter projectLevelVariablesGetFilter() {
        return GitLabProjectLevelVariablesGetFilterBuilder.builder()
                .filterEnvironmentScope("filter[environment_scope]")
                .build();
    }

    public static GitLabProjectLevelVariablesUpdateFilter projectLevelVariablesUpdateFilter() {
        return GitLabProjectLevelVariablesUpdateFilterBuilder.builder()
                .environmentScope("environment_scope")
                .build();
    }

    public static GitLabProjectLevelVariablesUpdatePayload projectLevelVariablesUpdatePayload() {
        return GitLabProjectLevelVariablesUpdatePayloadBuilder.builder()
                .value("value")
                .isProtected(true)
                .masked(true)
                .environmentScope("environment_scope")
                .raw(true)
                .variableType(GitLabVariableType.ENV_VAR)
                .filter(projectLevelVariablesUpdateFilter())
                .description("description")
                .build();
    }
}
