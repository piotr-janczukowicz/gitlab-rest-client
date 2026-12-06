package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabLdapGroupLink(
        @Nullable String cn,
        @Nullable GitLabAccessLevel groupAccess,
        @Nullable String provider,
        @Nullable String filter,
        @Nullable Long memberRoleId) {}
