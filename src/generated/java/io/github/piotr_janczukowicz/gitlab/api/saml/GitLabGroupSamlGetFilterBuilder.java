package io.github.piotr_janczukowicz.gitlab.api.saml;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSamlGetFilterBuilder {

    private String provider;

    private GitLabGroupSamlGetFilterBuilder() {}

    public static GitLabGroupSamlGetFilterBuilder builder() {
        return new GitLabGroupSamlGetFilterBuilder();
    }

    public static GitLabGroupSamlGetFilterBuilder builder(final GitLabGroupSamlGetFilter from) {
        return new GitLabGroupSamlGetFilterBuilder()
                .provider(from.provider());
    }

    public GitLabGroupSamlGetFilterBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitLabGroupSamlGetFilter build() {
        return new GitLabGroupSamlGetFilter(provider);
    }
}
