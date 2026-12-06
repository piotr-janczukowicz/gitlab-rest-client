package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIdentityBuilder {

    private String provider;
    private String externUid;
    private Long samlProviderId;

    private GitLabIdentityBuilder() {}

    public static GitLabIdentityBuilder builder() {
        return new GitLabIdentityBuilder();
    }

    public static GitLabIdentityBuilder builder(final GitLabIdentity from) {
        return new GitLabIdentityBuilder()
                .provider(from.provider())
                .externUid(from.externUid())
                .samlProviderId(from.samlProviderId());
    }

    public GitLabIdentityBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitLabIdentityBuilder externUid(final String externUid) {
        this.externUid = externUid;
        return this;
    }

    public GitLabIdentityBuilder samlProviderId(final Long samlProviderId) {
        this.samlProviderId = samlProviderId;
        return this;
    }

    public GitLabIdentity build() {
        return new GitLabIdentity(provider, externUid, samlProviderId);
    }
}
