package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateAllow(
        @Deprecated @Nullable Boolean allowLocalRequestsFromHooksAndServices,
        @Nullable Boolean allowRunnerRegistrationToken,
        @Nullable String allowAccountDeletion,
        @Nullable String allowApplicationDefaultCredentialsForOfflineTransfer,
        @Nullable String allowBypassPlaceholderConfirmation,
        @Nullable String allowLocalRequestsFromSystemHooks,
        @Nullable String allowLocalRequestsFromWebHooksAndServices,
        @Nullable String allowProjectCreationForGuestAndBelow,
        @Nullable String allowS3CompatibleStorageForOfflineTransfer,
        @Nullable String allowAllIntegrations,
        @Nullable String allowGroupOwnersToManageLdap,
        @Nullable String allowPossibleSpam,
        @Nullable String allowContributionMappingToAdmins,
        @Nullable String allowDeployTokensAndKeysWithExternalAuthn,
        @Nullable String allowTopLevelGroupOwnersToCreateServiceAccounts) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code allowApplicationDefaultCredentialsForOfflineTransfer},
     *     {@code allowDeployTokensAndKeysWithExternalAuthn} redacted
     */
    @Override
    public String toString() {
        return "GitLabSettingsUpdateAllow[allowLocalRequestsFromHooksAndServices="
                + allowLocalRequestsFromHooksAndServices + ", allowRunnerRegistrationToken="
                + allowRunnerRegistrationToken + ", allowAccountDeletion=" + allowAccountDeletion
                + ", allowApplicationDefaultCredentialsForOfflineTransfer=<redacted>, allowBypassPlaceholderConfirmation="
                + allowBypassPlaceholderConfirmation + ", allowLocalRequestsFromSystemHooks="
                + allowLocalRequestsFromSystemHooks + ", allowLocalRequestsFromWebHooksAndServices="
                + allowLocalRequestsFromWebHooksAndServices + ", allowProjectCreationForGuestAndBelow="
                + allowProjectCreationForGuestAndBelow + ", allowS3CompatibleStorageForOfflineTransfer="
                + allowS3CompatibleStorageForOfflineTransfer + ", allowAllIntegrations=" + allowAllIntegrations
                + ", allowGroupOwnersToManageLdap=" + allowGroupOwnersToManageLdap + ", allowPossibleSpam="
                + allowPossibleSpam + ", allowContributionMappingToAdmins=" + allowContributionMappingToAdmins
                + ", allowDeployTokensAndKeysWithExternalAuthn=<redacted>, allowTopLevelGroupOwnersToCreateServiceAccounts="
                + allowTopLevelGroupOwnersToCreateServiceAccounts + "]";
    }
}
