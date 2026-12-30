package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateGroup(
        @Nullable Integer groupRunnerTokenExpirationInterval,
        @Nullable Integer groupRelationsExportLimit,
        @Nullable Integer groupRelationsExportDownloadLimit,
        @Nullable Integer groupApiLimit,
        @Nullable Integer groupArchiveUnarchiveApiLimit,
        @Nullable Integer groupCreateLimit,
        @Nullable Integer groupHooksCreateLimit,
        @Nullable Integer groupDownloadExportLimit,
        @Nullable Integer groupExportLimit,
        @Nullable Integer groupImportLimit,
        @Nullable Integer groupInvitedGroupsApiLimit,
        @Nullable Integer groupProjectsApiLimit,
        @Nullable Integer groupSharedGroupsApiLimit,
        @Nullable Integer groupAuditEventsApiLimit,
        @Nullable Boolean groupOwnersCanManageDefaultBranchProtection,
        @Nullable Integer groupSecretsLimit) {}
