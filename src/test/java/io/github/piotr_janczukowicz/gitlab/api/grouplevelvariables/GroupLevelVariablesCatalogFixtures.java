package io.github.piotr_janczukowicz.gitlab.api.grouplevelvariables;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;

public final class GroupLevelVariablesCatalogFixtures {

    private GroupLevelVariablesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupLevelVariablesCreatePayload groupLevelVariablesCreatePayload() {
        return GitLabGroupLevelVariablesCreatePayloadBuilder.builder()
                .key("key")
                .value("value")
                .isProtected(true)
                .maskedAndHidden(true)
                .masked(true)
                .raw(true)
                .variableType(GitLabVariableType.ENV_VAR)
                .environmentScope("environment_scope")
                .description("description")
                .build();
    }

    public static GitLabGroupLevelVariablesUpdatePayload groupLevelVariablesUpdatePayload() {
        return GitLabGroupLevelVariablesUpdatePayloadBuilder.builder()
                .value("value")
                .isProtected(true)
                .masked(true)
                .raw(true)
                .variableType(GitLabVariableType.ENV_VAR)
                .environmentScope("environment_scope")
                .description("description")
                .build();
    }
}
