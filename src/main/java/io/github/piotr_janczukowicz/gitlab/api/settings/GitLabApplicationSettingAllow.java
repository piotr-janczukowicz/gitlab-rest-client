package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingAllow(
        @Nullable String allowLocalRequestsFromWebHooksAndServices,
        @Nullable String allowLocalRequestsFromSystemHooks,
        @Nullable String allowPossibleSpam,
        @Nullable String allowBypassPlaceholderConfirmation,
        @Nullable String allowContributionMappingToAdmins,
        @Nullable String allowS3CompatibleStorageForOfflineTransfer,
        @Nullable String allowApplicationDefaultCredentialsForOfflineTransfer,
        @Nullable String allowRunnerRegistrationToken,
        @Nullable String allowAccountDeletion,
        @Nullable String allowProjectCreationForGuestAndBelow,
        @Nullable String allowAllIntegrations,
        @Nullable String allowGroupOwnersToManageLdap,
        @Nullable String allowDeployTokensAndKeysWithExternalAuthn,
        @Nullable String allowLocalRequestsFromHooksAndServices,
        @Nullable String allowTopLevelGroupOwnersToCreateServiceAccounts) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code allowApplicationDefaultCredentialsForOfflineTransfer},
     *     {@code allowRunnerRegistrationToken}, {@code allowDeployTokensAndKeysWithExternalAuthn} redacted
     */
    @Override
    public String toString() {
        return "GitLabApplicationSettingAllow[allowLocalRequestsFromWebHooksAndServices="
                + allowLocalRequestsFromWebHooksAndServices + ", allowLocalRequestsFromSystemHooks="
                + allowLocalRequestsFromSystemHooks + ", allowPossibleSpam=" + allowPossibleSpam
                + ", allowBypassPlaceholderConfirmation=" + allowBypassPlaceholderConfirmation
                + ", allowContributionMappingToAdmins=" + allowContributionMappingToAdmins
                + ", allowS3CompatibleStorageForOfflineTransfer=" + allowS3CompatibleStorageForOfflineTransfer
                + ", allowApplicationDefaultCredentialsForOfflineTransfer=<redacted>, allowRunnerRegistrationToken=<redacted>, allowAccountDeletion="
                + allowAccountDeletion + ", allowProjectCreationForGuestAndBelow="
                + allowProjectCreationForGuestAndBelow + ", allowAllIntegrations=" + allowAllIntegrations
                + ", allowGroupOwnersToManageLdap=" + allowGroupOwnersToManageLdap
                + ", allowDeployTokensAndKeysWithExternalAuthn=<redacted>, allowLocalRequestsFromHooksAndServices="
                + allowLocalRequestsFromHooksAndServices + ", allowTopLevelGroupOwnersToCreateServiceAccounts="
                + allowTopLevelGroupOwnersToCreateServiceAccounts + "]";
    }
}
