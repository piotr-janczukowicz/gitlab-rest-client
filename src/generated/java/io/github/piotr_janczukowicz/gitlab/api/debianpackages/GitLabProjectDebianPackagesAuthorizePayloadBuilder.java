package io.github.piotr_janczukowicz.gitlab.api.debianpackages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDebianPackagesAuthorizePayloadBuilder {

    private String distribution;
    private String component;

    private GitLabProjectDebianPackagesAuthorizePayloadBuilder() {}

    public static GitLabProjectDebianPackagesAuthorizePayloadBuilder builder() {
        return new GitLabProjectDebianPackagesAuthorizePayloadBuilder();
    }

    public static GitLabProjectDebianPackagesAuthorizePayloadBuilder builder(final GitLabProjectDebianPackagesAuthorizePayload from) {
        return new GitLabProjectDebianPackagesAuthorizePayloadBuilder()
                .distribution(from.distribution())
                .component(from.component());
    }

    public GitLabProjectDebianPackagesAuthorizePayloadBuilder distribution(final String distribution) {
        this.distribution = distribution;
        return this;
    }

    public GitLabProjectDebianPackagesAuthorizePayloadBuilder component(final String component) {
        this.component = component;
        return this;
    }

    public GitLabProjectDebianPackagesAuthorizePayload build() {
        return new GitLabProjectDebianPackagesAuthorizePayload(distribution, component);
    }
}
