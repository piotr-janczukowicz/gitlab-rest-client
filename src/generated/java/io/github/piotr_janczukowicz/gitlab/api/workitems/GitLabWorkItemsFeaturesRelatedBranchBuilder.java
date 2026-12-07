package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDetailedStatusEntity;

@Generated
public final class GitLabWorkItemsFeaturesRelatedBranchBuilder {

    private String name;
    private String comparePath;
    private GitLabDetailedStatusEntity pipelineStatus;

    private GitLabWorkItemsFeaturesRelatedBranchBuilder() {}

    public static GitLabWorkItemsFeaturesRelatedBranchBuilder builder() {
        return new GitLabWorkItemsFeaturesRelatedBranchBuilder();
    }

    public static GitLabWorkItemsFeaturesRelatedBranchBuilder builder(final GitLabWorkItemsFeaturesRelatedBranch from) {
        return new GitLabWorkItemsFeaturesRelatedBranchBuilder()
                .name(from.name())
                .comparePath(from.comparePath())
                .pipelineStatus(from.pipelineStatus());
    }

    public GitLabWorkItemsFeaturesRelatedBranchBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWorkItemsFeaturesRelatedBranchBuilder comparePath(final String comparePath) {
        this.comparePath = comparePath;
        return this;
    }

    public GitLabWorkItemsFeaturesRelatedBranchBuilder pipelineStatus(final GitLabDetailedStatusEntity pipelineStatus) {
        this.pipelineStatus = pipelineStatus;
        return this;
    }

    public GitLabWorkItemsFeaturesRelatedBranch build() {
        return new GitLabWorkItemsFeaturesRelatedBranch(name, comparePath, pipelineStatus);
    }
}
