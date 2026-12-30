package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateAllow(
        @Deprecated @Nullable Boolean allowLocalRequestsFromHooksAndServices,
        @Nullable Boolean allowRunnerRegistrationToken,
        @Nullable Boolean allowAccountDeletion,
        @Nullable Boolean allowApplicationDefaultCredentialsForOfflineTransfer,
        @Nullable Boolean allowBypassPlaceholderConfirmation,
        @Nullable Boolean allowLocalRequestsFromSystemHooks,
        @Nullable Boolean allowLocalRequestsFromWebHooksAndServices,
        @Nullable Boolean allowProjectCreationForGuestAndBelow,
        @Nullable Boolean allowS3CompatibleStorageForOfflineTransfer,
        @Nullable Boolean allowAllIntegrations,
        @Nullable Boolean allowGroupOwnersToManageLdap,
        @Nullable String allowPossibleSpam,
        @Nullable String allowContributionMappingToAdmins,
        @Nullable String allowDeployTokensAndKeysWithExternalAuthn,
        @Nullable String allowTopLevelGroupOwnersToCreateServiceAccounts) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code allowDeployTokensAndKeysWithExternalAuthn} redacted
     */
    @Override
    public String toString() {
        return "GitLabSettingsUpdateAllow[allowLocalRequestsFromHooksAndServices="
                + allowLocalRequestsFromHooksAndServices + ", allowRunnerRegistrationToken="
                + allowRunnerRegistrationToken + ", allowAccountDeletion=" + allowAccountDeletion
                + ", allowApplicationDefaultCredentialsForOfflineTransfer="
                + allowApplicationDefaultCredentialsForOfflineTransfer + ", allowBypassPlaceholderConfirmation="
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
