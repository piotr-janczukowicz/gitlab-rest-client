package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingGroup(
        @Nullable String groupCreateLimit,
        @Nullable String groupImportLimit,
        @Nullable String groupExportLimit,
        @Nullable String groupDownloadExportLimit,
        @Nullable String groupRelationsExportLimit,
        @Nullable String groupRelationsExportDownloadLimit,
        @Nullable String groupRunnerTokenExpirationInterval,
        @Nullable String groupApiLimit,
        @Nullable String groupArchiveUnarchiveApiLimit,
        @Nullable String groupInvitedGroupsApiLimit,
        @Nullable String groupSharedGroupsApiLimit,
        @Nullable String groupProjectsApiLimit,
        @Nullable String groupHooksCreateLimit,
        @Nullable String groupSecretsLimit,
        @Nullable String groupAuditEventsApiLimit,
        @Nullable String groupOwnersCanManageDefaultBranchProtection) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code groupRunnerTokenExpirationInterval}, {@code groupSecretsLimit} redacted
     */
    @Override
    public String toString() {
        return "GitLabApplicationSettingGroup[groupCreateLimit=" + groupCreateLimit + ", groupImportLimit="
                + groupImportLimit + ", groupExportLimit=" + groupExportLimit + ", groupDownloadExportLimit="
                + groupDownloadExportLimit + ", groupRelationsExportLimit=" + groupRelationsExportLimit
                + ", groupRelationsExportDownloadLimit=" + groupRelationsExportDownloadLimit
                + ", groupRunnerTokenExpirationInterval=<redacted>, groupApiLimit=" + groupApiLimit
                + ", groupArchiveUnarchiveApiLimit=" + groupArchiveUnarchiveApiLimit + ", groupInvitedGroupsApiLimit="
                + groupInvitedGroupsApiLimit + ", groupSharedGroupsApiLimit=" + groupSharedGroupsApiLimit
                + ", groupProjectsApiLimit=" + groupProjectsApiLimit + ", groupHooksCreateLimit="
                + groupHooksCreateLimit + ", groupSecretsLimit=<redacted>, groupAuditEventsApiLimit="
                + groupAuditEventsApiLimit + ", groupOwnersCanManageDefaultBranchProtection="
                + groupOwnersCanManageDefaultBranchProtection + "]";
    }
}
