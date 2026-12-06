package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPipelinesMetadataPayloadBuilder {

    private String name;

    private GitLabProjectPipelinesMetadataPayloadBuilder() {}

    public static GitLabProjectPipelinesMetadataPayloadBuilder builder() {
        return new GitLabProjectPipelinesMetadataPayloadBuilder();
    }

    public static GitLabProjectPipelinesMetadataPayloadBuilder builder(final GitLabProjectPipelinesMetadataPayload from) {
        return new GitLabProjectPipelinesMetadataPayloadBuilder()
                .name(from.name());
    }

    public GitLabProjectPipelinesMetadataPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectPipelinesMetadataPayload build() {
        return new GitLabProjectPipelinesMetadataPayload(name);
    }
}
