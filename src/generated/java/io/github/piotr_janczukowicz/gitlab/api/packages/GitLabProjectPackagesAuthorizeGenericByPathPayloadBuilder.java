package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPackagesAuthorizeGenericByPathPayloadBuilder {

    private GitLabProjectPackagesAuthorizeGenericByPathStatus status;

    private GitLabProjectPackagesAuthorizeGenericByPathPayloadBuilder() {}

    public static GitLabProjectPackagesAuthorizeGenericByPathPayloadBuilder builder() {
        return new GitLabProjectPackagesAuthorizeGenericByPathPayloadBuilder();
    }

    public static GitLabProjectPackagesAuthorizeGenericByPathPayloadBuilder builder(final GitLabProjectPackagesAuthorizeGenericByPathPayload from) {
        return new GitLabProjectPackagesAuthorizeGenericByPathPayloadBuilder()
                .status(from.status());
    }

    public GitLabProjectPackagesAuthorizeGenericByPathPayloadBuilder status(final GitLabProjectPackagesAuthorizeGenericByPathStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectPackagesAuthorizeGenericByPathPayload build() {
        return new GitLabProjectPackagesAuthorizeGenericByPathPayload(status);
    }
}
