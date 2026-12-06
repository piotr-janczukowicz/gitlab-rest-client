package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabProjectPublishCatalogPayloadBuilder {

    private Map<String, Object> metadata;

    private GitLabProjectPublishCatalogPayloadBuilder() {}

    public static GitLabProjectPublishCatalogPayloadBuilder builder() {
        return new GitLabProjectPublishCatalogPayloadBuilder();
    }

    public static GitLabProjectPublishCatalogPayloadBuilder builder(final GitLabProjectPublishCatalogPayload from) {
        return new GitLabProjectPublishCatalogPayloadBuilder()
                .metadata(from.metadata());
    }

    public GitLabProjectPublishCatalogPayloadBuilder metadata(final Map<String, Object> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitLabProjectPublishCatalogPayload build() {
        return new GitLabProjectPublishCatalogPayload(metadata);
    }
}
