package io.github.piotr_janczukowicz.gitlab.api.ldap;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabLdapGroupBuilder {

    private String cn;

    private GitLabLdapGroupBuilder() {}

    public static GitLabLdapGroupBuilder builder() {
        return new GitLabLdapGroupBuilder();
    }

    public static GitLabLdapGroupBuilder builder(final GitLabLdapGroup from) {
        return new GitLabLdapGroupBuilder()
                .cn(from.cn());
    }

    public GitLabLdapGroupBuilder cn(final String cn) {
        this.cn = cn;
        return this;
    }

    public GitLabLdapGroup build() {
        return new GitLabLdapGroup(cn);
    }
}
