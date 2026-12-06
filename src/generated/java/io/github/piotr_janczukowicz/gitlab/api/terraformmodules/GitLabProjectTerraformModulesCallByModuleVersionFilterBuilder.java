package io.github.piotr_janczukowicz.gitlab.api.terraformmodules;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectTerraformModulesCallByModuleVersionFilterBuilder {

    private GitLabProjectTerraformModulesCallByModuleVersionTerraformGet terraformGet;

    private GitLabProjectTerraformModulesCallByModuleVersionFilterBuilder() {}

    public static GitLabProjectTerraformModulesCallByModuleVersionFilterBuilder builder() {
        return new GitLabProjectTerraformModulesCallByModuleVersionFilterBuilder();
    }

    public static GitLabProjectTerraformModulesCallByModuleVersionFilterBuilder builder(final GitLabProjectTerraformModulesCallByModuleVersionFilter from) {
        return new GitLabProjectTerraformModulesCallByModuleVersionFilterBuilder()
                .terraformGet(from.terraformGet());
    }

    public GitLabProjectTerraformModulesCallByModuleVersionFilterBuilder terraformGet(final GitLabProjectTerraformModulesCallByModuleVersionTerraformGet terraformGet) {
        this.terraformGet = terraformGet;
        return this;
    }

    public GitLabProjectTerraformModulesCallByModuleVersionFilter build() {
        return new GitLabProjectTerraformModulesCallByModuleVersionFilter(terraformGet);
    }
}
