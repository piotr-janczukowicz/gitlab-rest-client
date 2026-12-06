package io.github.piotr_janczukowicz.gitlab.api.ldapgrouplinks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupLdapGroupLinksCreatePayload(
        @Nullable String cn,
        @Nullable String filter,
        GitLabAccessLevel groupAccess,
        String provider,
        @Nullable Long memberRoleId) {
    public GitLabGroupLdapGroupLinksCreatePayload {
        requireNonNull(groupAccess, "groupAccess");
        requireNonNull(provider, "provider");
        if ((cn == null && filter == null) || (cn != null && filter != null)) {
            throw new IllegalArgumentException("exactly one of cn or filter is required");
        }
    }
}
