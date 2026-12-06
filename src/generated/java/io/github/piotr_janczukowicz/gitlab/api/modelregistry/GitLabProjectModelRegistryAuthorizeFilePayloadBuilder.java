package io.github.piotr_janczukowicz.gitlab.api.modelregistry;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectModelRegistryAuthorizeFilePayloadBuilder {

    private GitLabProjectModelRegistryAuthorizeFileStatus status;

    private GitLabProjectModelRegistryAuthorizeFilePayloadBuilder() {}

    public static GitLabProjectModelRegistryAuthorizeFilePayloadBuilder builder() {
        return new GitLabProjectModelRegistryAuthorizeFilePayloadBuilder();
    }

    public static GitLabProjectModelRegistryAuthorizeFilePayloadBuilder builder(final GitLabProjectModelRegistryAuthorizeFilePayload from) {
        return new GitLabProjectModelRegistryAuthorizeFilePayloadBuilder()
                .status(from.status());
    }

    public GitLabProjectModelRegistryAuthorizeFilePayloadBuilder status(final GitLabProjectModelRegistryAuthorizeFileStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectModelRegistryAuthorizeFilePayload build() {
        return new GitLabProjectModelRegistryAuthorizeFilePayload(status);
    }
}
