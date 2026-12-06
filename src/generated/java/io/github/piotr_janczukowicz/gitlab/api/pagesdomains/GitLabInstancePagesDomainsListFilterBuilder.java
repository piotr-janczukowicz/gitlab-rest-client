package io.github.piotr_janczukowicz.gitlab.api.pagesdomains;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstancePagesDomainsListFilterBuilder {

    private String domain;

    private GitLabInstancePagesDomainsListFilterBuilder() {}

    public static GitLabInstancePagesDomainsListFilterBuilder builder() {
        return new GitLabInstancePagesDomainsListFilterBuilder();
    }

    public static GitLabInstancePagesDomainsListFilterBuilder builder(final GitLabInstancePagesDomainsListFilter from) {
        return new GitLabInstancePagesDomainsListFilterBuilder()
                .domain(from.domain());
    }

    public GitLabInstancePagesDomainsListFilterBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitLabInstancePagesDomainsListFilter build() {
        return new GitLabInstancePagesDomainsListFilter(domain);
    }
}
