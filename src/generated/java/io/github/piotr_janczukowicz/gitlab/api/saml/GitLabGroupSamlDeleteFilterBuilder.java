package io.github.piotr_janczukowicz.gitlab.api.saml;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSamlDeleteFilterBuilder {

    private String provider;

    private GitLabGroupSamlDeleteFilterBuilder() {}

    public static GitLabGroupSamlDeleteFilterBuilder builder() {
        return new GitLabGroupSamlDeleteFilterBuilder();
    }

    public static GitLabGroupSamlDeleteFilterBuilder builder(final GitLabGroupSamlDeleteFilter from) {
        return new GitLabGroupSamlDeleteFilterBuilder()
                .provider(from.provider());
    }

    public GitLabGroupSamlDeleteFilterBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitLabGroupSamlDeleteFilter build() {
        return new GitLabGroupSamlDeleteFilter(provider);
    }
}
