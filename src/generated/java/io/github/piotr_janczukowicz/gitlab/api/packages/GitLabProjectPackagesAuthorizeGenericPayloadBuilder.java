package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPackagesAuthorizeGenericPayloadBuilder {

    private GitLabProjectPackagesAuthorizeGenericStatus status;

    private GitLabProjectPackagesAuthorizeGenericPayloadBuilder() {}

    public static GitLabProjectPackagesAuthorizeGenericPayloadBuilder builder() {
        return new GitLabProjectPackagesAuthorizeGenericPayloadBuilder();
    }

    public static GitLabProjectPackagesAuthorizeGenericPayloadBuilder builder(final GitLabProjectPackagesAuthorizeGenericPayload from) {
        return new GitLabProjectPackagesAuthorizeGenericPayloadBuilder()
                .status(from.status());
    }

    public GitLabProjectPackagesAuthorizeGenericPayloadBuilder status(final GitLabProjectPackagesAuthorizeGenericStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectPackagesAuthorizeGenericPayload build() {
        return new GitLabProjectPackagesAuthorizeGenericPayload(status);
    }
}
