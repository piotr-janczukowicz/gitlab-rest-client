package io.github.piotr_janczukowicz.gitlab.api.memberroles;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupMemberRolesCreateAdminMemberRolePayload(
        @Nullable String name,
        @Nullable String description,
        @Nullable Boolean readAdminCicd,
        @Nullable Boolean readAdminGroups,
        @Nullable Boolean readAdminProjects,
        @Nullable Boolean readAdminSubscription,
        @Nullable Boolean readAdminMonitoring,
        @Nullable Boolean readAdminUsers) {}
