package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCommitsCreatePayloadBuilder {

    private GitLabProjectCommitsCreateState state;
    private String ref;
    private String targetUrl;
    private String description;
    private String name;
    private String context;
    private Double coverage;
    private Long pipelineId;

    private GitLabProjectCommitsCreatePayloadBuilder() {}

    public static GitLabProjectCommitsCreatePayloadBuilder builder() {
        return new GitLabProjectCommitsCreatePayloadBuilder();
    }

    public static GitLabProjectCommitsCreatePayloadBuilder builder(final GitLabProjectCommitsCreatePayload from) {
        return new GitLabProjectCommitsCreatePayloadBuilder()
                .state(from.state())
                .ref(from.ref())
                .targetUrl(from.targetUrl())
                .description(from.description())
                .name(from.name())
                .context(from.context())
                .coverage(from.coverage())
                .pipelineId(from.pipelineId());
    }

    public GitLabProjectCommitsCreatePayloadBuilder state(final GitLabProjectCommitsCreateState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectCommitsCreatePayloadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectCommitsCreatePayloadBuilder targetUrl(final String targetUrl) {
        this.targetUrl = targetUrl;
        return this;
    }

    public GitLabProjectCommitsCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectCommitsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectCommitsCreatePayloadBuilder context(final String context) {
        this.context = context;
        return this;
    }

    public GitLabProjectCommitsCreatePayloadBuilder coverage(final Double coverage) {
        this.coverage = coverage;
        return this;
    }

    public GitLabProjectCommitsCreatePayloadBuilder pipelineId(final Long pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }

    public GitLabProjectCommitsCreatePayload build() {
        return new GitLabProjectCommitsCreatePayload(state, ref, targetUrl, description, name, context, coverage, pipelineId);
    }
}
