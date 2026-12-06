package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeTrainsCreateMergeRequestPayloadBuilder {

    private String sha;
    private Boolean squash;
    private Boolean whenPipelineSucceeds;
    private Boolean autoMerge;

    private GitLabProjectMergeTrainsCreateMergeRequestPayloadBuilder() {}

    public static GitLabProjectMergeTrainsCreateMergeRequestPayloadBuilder builder() {
        return new GitLabProjectMergeTrainsCreateMergeRequestPayloadBuilder();
    }

    public static GitLabProjectMergeTrainsCreateMergeRequestPayloadBuilder builder(final GitLabProjectMergeTrainsCreateMergeRequestPayload from) {
        return new GitLabProjectMergeTrainsCreateMergeRequestPayloadBuilder()
                .sha(from.sha())
                .squash(from.squash())
                .whenPipelineSucceeds(from.whenPipelineSucceeds())
                .autoMerge(from.autoMerge());
    }

    public GitLabProjectMergeTrainsCreateMergeRequestPayloadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabProjectMergeTrainsCreateMergeRequestPayloadBuilder squash(final Boolean squash) {
        this.squash = squash;
        return this;
    }

    public GitLabProjectMergeTrainsCreateMergeRequestPayloadBuilder whenPipelineSucceeds(final Boolean whenPipelineSucceeds) {
        this.whenPipelineSucceeds = whenPipelineSucceeds;
        return this;
    }

    public GitLabProjectMergeTrainsCreateMergeRequestPayloadBuilder autoMerge(final Boolean autoMerge) {
        this.autoMerge = autoMerge;
        return this;
    }

    public GitLabProjectMergeTrainsCreateMergeRequestPayload build() {
        return new GitLabProjectMergeTrainsCreateMergeRequestPayload(sha, squash, whenPipelineSucceeds, autoMerge);
    }
}
