package io.github.piotr_janczukowicz.gitlab.api.topics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTopicsMergePayloadBuilder {

    private long sourceTopicId;
    private long targetTopicId;

    private GitLabTopicsMergePayloadBuilder() {}

    public static GitLabTopicsMergePayloadBuilder builder() {
        return new GitLabTopicsMergePayloadBuilder();
    }

    public static GitLabTopicsMergePayloadBuilder builder(final GitLabTopicsMergePayload from) {
        return new GitLabTopicsMergePayloadBuilder()
                .sourceTopicId(from.sourceTopicId())
                .targetTopicId(from.targetTopicId());
    }

    public GitLabTopicsMergePayloadBuilder sourceTopicId(final long sourceTopicId) {
        this.sourceTopicId = sourceTopicId;
        return this;
    }

    public GitLabTopicsMergePayloadBuilder targetTopicId(final long targetTopicId) {
        this.targetTopicId = targetTopicId;
        return this;
    }

    public GitLabTopicsMergePayload build() {
        return new GitLabTopicsMergePayload(sourceTopicId, targetTopicId);
    }
}
