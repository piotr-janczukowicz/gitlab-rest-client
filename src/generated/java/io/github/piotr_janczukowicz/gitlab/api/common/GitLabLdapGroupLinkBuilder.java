package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabLdapGroupLinkBuilder {

    private String cn;
    private GitLabAccessLevel groupAccess;
    private String provider;
    private String filter;
    private Long memberRoleId;

    private GitLabLdapGroupLinkBuilder() {}

    public static GitLabLdapGroupLinkBuilder builder() {
        return new GitLabLdapGroupLinkBuilder();
    }

    public static GitLabLdapGroupLinkBuilder builder(final GitLabLdapGroupLink from) {
        return new GitLabLdapGroupLinkBuilder()
                .cn(from.cn())
                .groupAccess(from.groupAccess())
                .provider(from.provider())
                .filter(from.filter())
                .memberRoleId(from.memberRoleId());
    }

    public GitLabLdapGroupLinkBuilder cn(final String cn) {
        this.cn = cn;
        return this;
    }

    public GitLabLdapGroupLinkBuilder groupAccess(final GitLabAccessLevel groupAccess) {
        this.groupAccess = groupAccess;
        return this;
    }

    public GitLabLdapGroupLinkBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitLabLdapGroupLinkBuilder filter(final String filter) {
        this.filter = filter;
        return this;
    }

    public GitLabLdapGroupLinkBuilder memberRoleId(final Long memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabLdapGroupLink build() {
        return new GitLabLdapGroupLink(cn, groupAccess, provider, filter, memberRoleId);
    }
}
