package io.github.piotr_janczukowicz.gitlab.api.terraformmodules;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectTerraformModulesCallFilterBuilder {

    private GitLabProjectTerraformModulesCallTerraformGet terraformGet;

    private GitLabProjectTerraformModulesCallFilterBuilder() {}

    public static GitLabProjectTerraformModulesCallFilterBuilder builder() {
        return new GitLabProjectTerraformModulesCallFilterBuilder();
    }

    public static GitLabProjectTerraformModulesCallFilterBuilder builder(final GitLabProjectTerraformModulesCallFilter from) {
        return new GitLabProjectTerraformModulesCallFilterBuilder()
                .terraformGet(from.terraformGet());
    }

    public GitLabProjectTerraformModulesCallFilterBuilder terraformGet(final GitLabProjectTerraformModulesCallTerraformGet terraformGet) {
        this.terraformGet = terraformGet;
        return this;
    }

    public GitLabProjectTerraformModulesCallFilter build() {
        return new GitLabProjectTerraformModulesCallFilter(terraformGet);
    }
}
