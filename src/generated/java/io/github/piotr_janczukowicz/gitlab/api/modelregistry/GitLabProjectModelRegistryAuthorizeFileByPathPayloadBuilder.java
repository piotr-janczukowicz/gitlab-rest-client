package io.github.piotr_janczukowicz.gitlab.api.modelregistry;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectModelRegistryAuthorizeFileByPathPayloadBuilder {

    private GitLabProjectModelRegistryAuthorizeFileByPathStatus status;

    private GitLabProjectModelRegistryAuthorizeFileByPathPayloadBuilder() {}

    public static GitLabProjectModelRegistryAuthorizeFileByPathPayloadBuilder builder() {
        return new GitLabProjectModelRegistryAuthorizeFileByPathPayloadBuilder();
    }

    public static GitLabProjectModelRegistryAuthorizeFileByPathPayloadBuilder builder(final GitLabProjectModelRegistryAuthorizeFileByPathPayload from) {
        return new GitLabProjectModelRegistryAuthorizeFileByPathPayloadBuilder()
                .status(from.status());
    }

    public GitLabProjectModelRegistryAuthorizeFileByPathPayloadBuilder status(final GitLabProjectModelRegistryAuthorizeFileByPathStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectModelRegistryAuthorizeFileByPathPayload build() {
        return new GitLabProjectModelRegistryAuthorizeFileByPathPayload(status);
    }
}
