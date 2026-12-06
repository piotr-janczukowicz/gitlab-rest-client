package io.github.piotr_janczukowicz.gitlab.api.terraformmodules;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabTerraformModuleVersionsBuilder {

    private List<Map<String, Object>> modules;

    private GitLabTerraformModuleVersionsBuilder() {}

    public static GitLabTerraformModuleVersionsBuilder builder() {
        return new GitLabTerraformModuleVersionsBuilder();
    }

    public static GitLabTerraformModuleVersionsBuilder builder(final GitLabTerraformModuleVersions from) {
        return new GitLabTerraformModuleVersionsBuilder()
                .modules(from.modules());
    }

    public GitLabTerraformModuleVersionsBuilder modules(final List<Map<String, Object>> modules) {
        this.modules = modules;
        return this;
    }

    public GitLabTerraformModuleVersions build() {
        return new GitLabTerraformModuleVersions(modules);
    }
}
