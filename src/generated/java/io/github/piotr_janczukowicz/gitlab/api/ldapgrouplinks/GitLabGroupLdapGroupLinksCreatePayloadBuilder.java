package io.github.piotr_janczukowicz.gitlab.api.ldapgrouplinks;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;

@Generated
public final class GitLabGroupLdapGroupLinksCreatePayloadBuilder {

    private String cn;
    private String filter;
    private GitLabAccessLevel groupAccess;
    private String provider;
    private Long memberRoleId;

    private GitLabGroupLdapGroupLinksCreatePayloadBuilder() {}

    public static GitLabGroupLdapGroupLinksCreatePayloadBuilder builder() {
        return new GitLabGroupLdapGroupLinksCreatePayloadBuilder();
    }

    public static GitLabGroupLdapGroupLinksCreatePayloadBuilder builder(final GitLabGroupLdapGroupLinksCreatePayload from) {
        return new GitLabGroupLdapGroupLinksCreatePayloadBuilder()
                .cn(from.cn())
                .filter(from.filter())
                .groupAccess(from.groupAccess())
                .provider(from.provider())
                .memberRoleId(from.memberRoleId());
    }

    public GitLabGroupLdapGroupLinksCreatePayloadBuilder cn(final String cn) {
        this.cn = cn;
        return this;
    }

    public GitLabGroupLdapGroupLinksCreatePayloadBuilder filter(final String filter) {
        this.filter = filter;
        return this;
    }

    public GitLabGroupLdapGroupLinksCreatePayloadBuilder groupAccess(final GitLabAccessLevel groupAccess) {
        this.groupAccess = groupAccess;
        return this;
    }

    public GitLabGroupLdapGroupLinksCreatePayloadBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitLabGroupLdapGroupLinksCreatePayloadBuilder memberRoleId(final Long memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabGroupLdapGroupLinksCreatePayload build() {
        return new GitLabGroupLdapGroupLinksCreatePayload(cn, filter, groupAccess, provider, memberRoleId);
    }
}
