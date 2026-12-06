package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateGroup(
        @Nullable Integer groupRunnerTokenExpirationInterval,
        @Nullable Integer groupRelationsExportLimit,
        @Nullable Integer groupRelationsExportDownloadLimit,
        @Nullable String groupApiLimit,
        @Nullable String groupArchiveUnarchiveApiLimit,
        @Nullable String groupCreateLimit,
        @Nullable String groupHooksCreateLimit,
        @Nullable String groupDownloadExportLimit,
        @Nullable String groupExportLimit,
        @Nullable String groupImportLimit,
        @Nullable String groupInvitedGroupsApiLimit,
        @Nullable String groupProjectsApiLimit,
        @Nullable String groupSharedGroupsApiLimit,
        @Nullable Integer groupAuditEventsApiLimit,
        @Nullable Boolean groupOwnersCanManageDefaultBranchProtection,
        @Nullable String groupSecretsLimit) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code groupSecretsLimit} redacted
     */
    @Override
    public String toString() {
        return "GitLabSettingsUpdateGroup[groupRunnerTokenExpirationInterval=" + groupRunnerTokenExpirationInterval
                + ", groupRelationsExportLimit=" + groupRelationsExportLimit + ", groupRelationsExportDownloadLimit="
                + groupRelationsExportDownloadLimit + ", groupApiLimit=" + groupApiLimit
                + ", groupArchiveUnarchiveApiLimit=" + groupArchiveUnarchiveApiLimit + ", groupCreateLimit="
                + groupCreateLimit + ", groupHooksCreateLimit=" + groupHooksCreateLimit + ", groupDownloadExportLimit="
                + groupDownloadExportLimit + ", groupExportLimit=" + groupExportLimit + ", groupImportLimit="
                + groupImportLimit + ", groupInvitedGroupsApiLimit=" + groupInvitedGroupsApiLimit
                + ", groupProjectsApiLimit=" + groupProjectsApiLimit + ", groupSharedGroupsApiLimit="
                + groupSharedGroupsApiLimit + ", groupAuditEventsApiLimit=" + groupAuditEventsApiLimit
                + ", groupOwnersCanManageDefaultBranchProtection=" + groupOwnersCanManageDefaultBranchProtection
                + ", groupSecretsLimit=<redacted>]";
    }
}
