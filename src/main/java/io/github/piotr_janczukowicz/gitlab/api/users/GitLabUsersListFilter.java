package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUsersListFilter(
        @Nullable String username,
        @Nullable String externUid,
        @Nullable String publicEmail,
        @Nullable String provider,
        @Nullable String search,
        @Nullable Boolean active,
        @Nullable Boolean humans,
        @Nullable Boolean external,
        @Nullable Boolean blocked,
        @Nullable Instant createdAfter,
        @Nullable Instant createdBefore,
        @Nullable Boolean withoutProjects,
        @Nullable Boolean withoutProjectBots,
        @Nullable Boolean admins,
        @Nullable String twoFactor,
        @Nullable Boolean excludeActive,
        @Nullable Boolean excludeExternal,
        @Nullable Boolean excludeHumans,
        @Nullable Boolean excludeInternal,
        @Nullable Boolean withCustomAttributes,

        @Nullable Map<String, Object> customAttributes,
        @Nullable Boolean skipLdap,
        @Nullable Boolean auditors) {
    public GitLabUsersListFilter {
        customAttributes = MapUtils.deepCopy(customAttributes);
    }

    public static GitLabUsersListFilter empty() {
        return GitLabUsersListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("username", username)
                .text("extern_uid", externUid)
                .text("public_email", publicEmail)
                .text("provider", provider)
                .text("search", search)
                .value("active", active)
                .value("humans", humans)
                .value("external", external)
                .value("blocked", blocked)
                .value("created_after", createdAfter)
                .value("created_before", createdBefore)
                .value("without_projects", withoutProjects)
                .value("without_project_bots", withoutProjectBots)
                .value("admins", admins)
                .text("two_factor", twoFactor)
                .value("exclude_active", excludeActive)
                .value("exclude_external", excludeExternal)
                .value("exclude_humans", excludeHumans)
                .value("exclude_internal", excludeInternal)
                .value("with_custom_attributes", withCustomAttributes)
                .map("custom_attributes", customAttributes)
                .value("skip_ldap", skipLdap)
                .value("auditors", auditors)
                .build();
    }
}
