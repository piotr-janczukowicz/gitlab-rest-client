package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateAllowBuilder {

    private Boolean allowLocalRequestsFromHooksAndServices;
    private Boolean allowRunnerRegistrationToken;
    private Boolean allowAccountDeletion;
    private Boolean allowApplicationDefaultCredentialsForOfflineTransfer;
    private Boolean allowBypassPlaceholderConfirmation;
    private Boolean allowLocalRequestsFromSystemHooks;
    private Boolean allowLocalRequestsFromWebHooksAndServices;
    private Boolean allowProjectCreationForGuestAndBelow;
    private Boolean allowS3CompatibleStorageForOfflineTransfer;
    private Boolean allowAllIntegrations;
    private Boolean allowGroupOwnersToManageLdap;
    private String allowPossibleSpam;
    private String allowContributionMappingToAdmins;
    private String allowDeployTokensAndKeysWithExternalAuthn;
    private String allowTopLevelGroupOwnersToCreateServiceAccounts;

    private GitLabSettingsUpdateAllowBuilder() {}

    public static GitLabSettingsUpdateAllowBuilder builder() {
        return new GitLabSettingsUpdateAllowBuilder();
    }

    public static GitLabSettingsUpdateAllowBuilder builder(final GitLabSettingsUpdateAllow from) {
        return new GitLabSettingsUpdateAllowBuilder()
                .allowLocalRequestsFromHooksAndServices(from.allowLocalRequestsFromHooksAndServices())
                .allowRunnerRegistrationToken(from.allowRunnerRegistrationToken())
                .allowAccountDeletion(from.allowAccountDeletion())
                .allowApplicationDefaultCredentialsForOfflineTransfer(from.allowApplicationDefaultCredentialsForOfflineTransfer())
                .allowBypassPlaceholderConfirmation(from.allowBypassPlaceholderConfirmation())
                .allowLocalRequestsFromSystemHooks(from.allowLocalRequestsFromSystemHooks())
                .allowLocalRequestsFromWebHooksAndServices(from.allowLocalRequestsFromWebHooksAndServices())
                .allowProjectCreationForGuestAndBelow(from.allowProjectCreationForGuestAndBelow())
                .allowS3CompatibleStorageForOfflineTransfer(from.allowS3CompatibleStorageForOfflineTransfer())
                .allowAllIntegrations(from.allowAllIntegrations())
                .allowGroupOwnersToManageLdap(from.allowGroupOwnersToManageLdap())
                .allowPossibleSpam(from.allowPossibleSpam())
                .allowContributionMappingToAdmins(from.allowContributionMappingToAdmins())
                .allowDeployTokensAndKeysWithExternalAuthn(from.allowDeployTokensAndKeysWithExternalAuthn())
                .allowTopLevelGroupOwnersToCreateServiceAccounts(from.allowTopLevelGroupOwnersToCreateServiceAccounts());
    }

    public GitLabSettingsUpdateAllowBuilder allowLocalRequestsFromHooksAndServices(final Boolean allowLocalRequestsFromHooksAndServices) {
        this.allowLocalRequestsFromHooksAndServices = allowLocalRequestsFromHooksAndServices;
        return this;
    }

    public GitLabSettingsUpdateAllowBuilder allowRunnerRegistrationToken(final Boolean allowRunnerRegistrationToken) {
        this.allowRunnerRegistrationToken = allowRunnerRegistrationToken;
        return this;
    }

    public GitLabSettingsUpdateAllowBuilder allowAccountDeletion(final Boolean allowAccountDeletion) {
        this.allowAccountDeletion = allowAccountDeletion;
        return this;
    }

    public GitLabSettingsUpdateAllowBuilder allowApplicationDefaultCredentialsForOfflineTransfer(final Boolean allowApplicationDefaultCredentialsForOfflineTransfer) {
        this.allowApplicationDefaultCredentialsForOfflineTransfer = allowApplicationDefaultCredentialsForOfflineTransfer;
        return this;
    }

    public GitLabSettingsUpdateAllowBuilder allowBypassPlaceholderConfirmation(final Boolean allowBypassPlaceholderConfirmation) {
        this.allowBypassPlaceholderConfirmation = allowBypassPlaceholderConfirmation;
        return this;
    }

    public GitLabSettingsUpdateAllowBuilder allowLocalRequestsFromSystemHooks(final Boolean allowLocalRequestsFromSystemHooks) {
        this.allowLocalRequestsFromSystemHooks = allowLocalRequestsFromSystemHooks;
        return this;
    }

    public GitLabSettingsUpdateAllowBuilder allowLocalRequestsFromWebHooksAndServices(final Boolean allowLocalRequestsFromWebHooksAndServices) {
        this.allowLocalRequestsFromWebHooksAndServices = allowLocalRequestsFromWebHooksAndServices;
        return this;
    }

    public GitLabSettingsUpdateAllowBuilder allowProjectCreationForGuestAndBelow(final Boolean allowProjectCreationForGuestAndBelow) {
        this.allowProjectCreationForGuestAndBelow = allowProjectCreationForGuestAndBelow;
        return this;
    }

    public GitLabSettingsUpdateAllowBuilder allowS3CompatibleStorageForOfflineTransfer(final Boolean allowS3CompatibleStorageForOfflineTransfer) {
        this.allowS3CompatibleStorageForOfflineTransfer = allowS3CompatibleStorageForOfflineTransfer;
        return this;
    }

    public GitLabSettingsUpdateAllowBuilder allowAllIntegrations(final Boolean allowAllIntegrations) {
        this.allowAllIntegrations = allowAllIntegrations;
        return this;
    }

    public GitLabSettingsUpdateAllowBuilder allowGroupOwnersToManageLdap(final Boolean allowGroupOwnersToManageLdap) {
        this.allowGroupOwnersToManageLdap = allowGroupOwnersToManageLdap;
        return this;
    }

    public GitLabSettingsUpdateAllowBuilder allowPossibleSpam(final String allowPossibleSpam) {
        this.allowPossibleSpam = allowPossibleSpam;
        return this;
    }

    public GitLabSettingsUpdateAllowBuilder allowContributionMappingToAdmins(final String allowContributionMappingToAdmins) {
        this.allowContributionMappingToAdmins = allowContributionMappingToAdmins;
        return this;
    }

    public GitLabSettingsUpdateAllowBuilder allowDeployTokensAndKeysWithExternalAuthn(final String allowDeployTokensAndKeysWithExternalAuthn) {
        this.allowDeployTokensAndKeysWithExternalAuthn = allowDeployTokensAndKeysWithExternalAuthn;
        return this;
    }

    public GitLabSettingsUpdateAllowBuilder allowTopLevelGroupOwnersToCreateServiceAccounts(final String allowTopLevelGroupOwnersToCreateServiceAccounts) {
        this.allowTopLevelGroupOwnersToCreateServiceAccounts = allowTopLevelGroupOwnersToCreateServiceAccounts;
        return this;
    }

    public GitLabSettingsUpdateAllow build() {
        return new GitLabSettingsUpdateAllow(allowLocalRequestsFromHooksAndServices, allowRunnerRegistrationToken, allowAccountDeletion, allowApplicationDefaultCredentialsForOfflineTransfer, allowBypassPlaceholderConfirmation, allowLocalRequestsFromSystemHooks, allowLocalRequestsFromWebHooksAndServices, allowProjectCreationForGuestAndBelow, allowS3CompatibleStorageForOfflineTransfer, allowAllIntegrations, allowGroupOwnersToManageLdap, allowPossibleSpam, allowContributionMappingToAdmins, allowDeployTokensAndKeysWithExternalAuthn, allowTopLevelGroupOwnersToCreateServiceAccounts);
    }
}
