package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiAllowedAgentsPipelineBuilder {

    private Long id;

    private GitLabCiAllowedAgentsPipelineBuilder() {}

    public static GitLabCiAllowedAgentsPipelineBuilder builder() {
        return new GitLabCiAllowedAgentsPipelineBuilder();
    }

    public static GitLabCiAllowedAgentsPipelineBuilder builder(final GitLabCiAllowedAgentsPipeline from) {
        return new GitLabCiAllowedAgentsPipelineBuilder()
                .id(from.id());
    }

    public GitLabCiAllowedAgentsPipelineBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiAllowedAgentsPipeline build() {
        return new GitLabCiAllowedAgentsPipeline(id);
    }
}
