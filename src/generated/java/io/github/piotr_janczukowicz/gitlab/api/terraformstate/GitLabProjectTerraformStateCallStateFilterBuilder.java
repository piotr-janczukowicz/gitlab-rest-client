package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectTerraformStateCallStateFilterBuilder {

    private String lockId;

    private GitLabProjectTerraformStateCallStateFilterBuilder() {}

    public static GitLabProjectTerraformStateCallStateFilterBuilder builder() {
        return new GitLabProjectTerraformStateCallStateFilterBuilder();
    }

    public static GitLabProjectTerraformStateCallStateFilterBuilder builder(final GitLabProjectTerraformStateCallStateFilter from) {
        return new GitLabProjectTerraformStateCallStateFilterBuilder()
                .lockId(from.lockId());
    }

    public GitLabProjectTerraformStateCallStateFilterBuilder lockId(final String lockId) {
        this.lockId = lockId;
        return this;
    }

    public GitLabProjectTerraformStateCallStateFilter build() {
        return new GitLabProjectTerraformStateCallStateFilter(lockId);
    }
}
