package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectTerraformStateDeleteStateLockFilterBuilder {

    private String lockId;

    private GitLabProjectTerraformStateDeleteStateLockFilterBuilder() {}

    public static GitLabProjectTerraformStateDeleteStateLockFilterBuilder builder() {
        return new GitLabProjectTerraformStateDeleteStateLockFilterBuilder();
    }

    public static GitLabProjectTerraformStateDeleteStateLockFilterBuilder builder(final GitLabProjectTerraformStateDeleteStateLockFilter from) {
        return new GitLabProjectTerraformStateDeleteStateLockFilterBuilder()
                .lockId(from.lockId());
    }

    public GitLabProjectTerraformStateDeleteStateLockFilterBuilder lockId(final String lockId) {
        this.lockId = lockId;
        return this;
    }

    public GitLabProjectTerraformStateDeleteStateLockFilter build() {
        return new GitLabProjectTerraformStateDeleteStateLockFilter(lockId);
    }
}
