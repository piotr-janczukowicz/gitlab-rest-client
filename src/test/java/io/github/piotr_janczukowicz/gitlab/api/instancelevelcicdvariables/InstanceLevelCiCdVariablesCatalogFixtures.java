package io.github.piotr_janczukowicz.gitlab.api.instancelevelcicdvariables;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;

public final class InstanceLevelCiCdVariablesCatalogFixtures {

    private InstanceLevelCiCdVariablesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabInstanceLevelCiCdVariablesCreatePayload instanceLevelCiCdVariablesCreatePayload() {
        return GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder.builder()
                .key("key")
                .description("description")
                .value("value")
                .isProtected(true)
                .masked(true)
                .raw(true)
                .variableType(GitLabVariableType.ENV_VAR)
                .build();
    }

    public static GitLabInstanceLevelCiCdVariablesUpdatePayload instanceLevelCiCdVariablesUpdatePayload() {
        return GitLabInstanceLevelCiCdVariablesUpdatePayloadBuilder.builder()
                .description("description")
                .value("value")
                .isProtected(true)
                .masked(true)
                .raw(true)
                .variableType(GitLabVariableType.ENV_VAR)
                .build();
    }
}
