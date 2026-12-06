package io.github.piotr_janczukowicz.gitlab.api.composerdistributions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectComposerDistributionsCreatePayloadBuilder {

    private String branch;
    private String tag;

    private GitLabProjectComposerDistributionsCreatePayloadBuilder() {}

    public static GitLabProjectComposerDistributionsCreatePayloadBuilder builder() {
        return new GitLabProjectComposerDistributionsCreatePayloadBuilder();
    }

    public static GitLabProjectComposerDistributionsCreatePayloadBuilder builder(final GitLabProjectComposerDistributionsCreatePayload from) {
        return new GitLabProjectComposerDistributionsCreatePayloadBuilder()
                .branch(from.branch())
                .tag(from.tag());
    }

    public GitLabProjectComposerDistributionsCreatePayloadBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitLabProjectComposerDistributionsCreatePayloadBuilder tag(final String tag) {
        this.tag = tag;
        return this;
    }

    public GitLabProjectComposerDistributionsCreatePayload build() {
        return new GitLabProjectComposerDistributionsCreatePayload(branch, tag);
    }
}
