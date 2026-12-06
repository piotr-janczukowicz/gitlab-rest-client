package io.github.piotr_janczukowicz.gitlab.api.terraformmodules;

import java.util.List;
import java.util.Map;

public final class TerraformModulesCatalogFixtures {

    private TerraformModulesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectTerraformModulesCallByModuleVersionFilter
            projectTerraformModulesCallByModuleVersionFilter() {
        return GitLabProjectTerraformModulesCallByModuleVersionFilterBuilder.builder()
                .terraformGet(GitLabProjectTerraformModulesCallByModuleVersionTerraformGet.N_1)
                .build();
    }

    public static GitLabProjectTerraformModulesCallFilter projectTerraformModulesCallFilter() {
        return GitLabProjectTerraformModulesCallFilterBuilder.builder()
                .terraformGet(GitLabProjectTerraformModulesCallTerraformGet.N_1)
                .build();
    }

    public static GitLabTerraformModuleVersion terraformModuleVersion() {
        return GitLabTerraformModuleVersionBuilder.builder()
                .name("name")
                .provider("provider")
                .providers(List.of("provider"))
                .root(Map.of("key", "value"))
                .source("source")
                .submodules(List.of("submodule"))
                .version("version")
                .versions(List.of("version"))
                .build();
    }

    public static GitLabTerraformModuleVersions terraformModuleVersions() {
        return GitLabTerraformModuleVersionsBuilder.builder()
                .modules(List.of(Map.of("key", "value")))
                .build();
    }
}
