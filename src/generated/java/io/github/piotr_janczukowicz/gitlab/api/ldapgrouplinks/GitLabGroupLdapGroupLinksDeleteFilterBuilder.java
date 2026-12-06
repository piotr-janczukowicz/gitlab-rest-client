package io.github.piotr_janczukowicz.gitlab.api.ldapgrouplinks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupLdapGroupLinksDeleteFilterBuilder {

    private String cn;
    private String filter;
    private String provider;

    private GitLabGroupLdapGroupLinksDeleteFilterBuilder() {}

    public static GitLabGroupLdapGroupLinksDeleteFilterBuilder builder() {
        return new GitLabGroupLdapGroupLinksDeleteFilterBuilder();
    }

    public static GitLabGroupLdapGroupLinksDeleteFilterBuilder builder(final GitLabGroupLdapGroupLinksDeleteFilter from) {
        return new GitLabGroupLdapGroupLinksDeleteFilterBuilder()
                .cn(from.cn())
                .filter(from.filter())
                .provider(from.provider());
    }

    public GitLabGroupLdapGroupLinksDeleteFilterBuilder cn(final String cn) {
        this.cn = cn;
        return this;
    }

    public GitLabGroupLdapGroupLinksDeleteFilterBuilder filter(final String filter) {
        this.filter = filter;
        return this;
    }

    public GitLabGroupLdapGroupLinksDeleteFilterBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitLabGroupLdapGroupLinksDeleteFilter build() {
        return new GitLabGroupLdapGroupLinksDeleteFilter(cn, filter, provider);
    }
}
