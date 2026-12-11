package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabProjectPublishCatalogPayloadBuilder {

    private String version;
    private Map<String, Object> metadata;

    private GitLabProjectPublishCatalogPayloadBuilder() {}

    public static GitLabProjectPublishCatalogPayloadBuilder builder() {
        return new GitLabProjectPublishCatalogPayloadBuilder();
    }

    public static GitLabProjectPublishCatalogPayloadBuilder builder(final GitLabProjectPublishCatalogPayload from) {
        return new GitLabProjectPublishCatalogPayloadBuilder()
                .version(from.version())
                .metadata(from.metadata());
    }

    public GitLabProjectPublishCatalogPayloadBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabProjectPublishCatalogPayloadBuilder metadata(final Map<String, Object> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitLabProjectPublishCatalogPayload build() {
        return new GitLabProjectPublishCatalogPayload(version, metadata);
    }
}
