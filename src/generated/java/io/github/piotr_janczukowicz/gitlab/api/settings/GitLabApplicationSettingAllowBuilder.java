package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingAllowBuilder {

    private String allowLocalRequestsFromWebHooksAndServices;
    private String allowLocalRequestsFromSystemHooks;
    private String allowPossibleSpam;
    private String allowBypassPlaceholderConfirmation;
    private String allowContributionMappingToAdmins;
    private String allowS3CompatibleStorageForOfflineTransfer;
    private String allowApplicationDefaultCredentialsForOfflineTransfer;
    private String allowRunnerRegistrationToken;
    private String allowAccountDeletion;
    private String allowProjectCreationForGuestAndBelow;
    private String allowAllIntegrations;
    private String allowGroupOwnersToManageLdap;
    private String allowDeployTokensAndKeysWithExternalAuthn;
    private String allowLocalRequestsFromHooksAndServices;
    private String allowTopLevelGroupOwnersToCreateServiceAccounts;

    private GitLabApplicationSettingAllowBuilder() {}

    public static GitLabApplicationSettingAllowBuilder builder() {
        return new GitLabApplicationSettingAllowBuilder();
    }

    public static GitLabApplicationSettingAllowBuilder builder(final GitLabApplicationSettingAllow from) {
        return new GitLabApplicationSettingAllowBuilder()
                .allowLocalRequestsFromWebHooksAndServices(from.allowLocalRequestsFromWebHooksAndServices())
                .allowLocalRequestsFromSystemHooks(from.allowLocalRequestsFromSystemHooks())
                .allowPossibleSpam(from.allowPossibleSpam())
                .allowBypassPlaceholderConfirmation(from.allowBypassPlaceholderConfirmation())
                .allowContributionMappingToAdmins(from.allowContributionMappingToAdmins())
                .allowS3CompatibleStorageForOfflineTransfer(from.allowS3CompatibleStorageForOfflineTransfer())
                .allowApplicationDefaultCredentialsForOfflineTransfer(from.allowApplicationDefaultCredentialsForOfflineTransfer())
                .allowRunnerRegistrationToken(from.allowRunnerRegistrationToken())
                .allowAccountDeletion(from.allowAccountDeletion())
                .allowProjectCreationForGuestAndBelow(from.allowProjectCreationForGuestAndBelow())
                .allowAllIntegrations(from.allowAllIntegrations())
                .allowGroupOwnersToManageLdap(from.allowGroupOwnersToManageLdap())
                .allowDeployTokensAndKeysWithExternalAuthn(from.allowDeployTokensAndKeysWithExternalAuthn())
                .allowLocalRequestsFromHooksAndServices(from.allowLocalRequestsFromHooksAndServices())
                .allowTopLevelGroupOwnersToCreateServiceAccounts(from.allowTopLevelGroupOwnersToCreateServiceAccounts());
    }

    public GitLabApplicationSettingAllowBuilder allowLocalRequestsFromWebHooksAndServices(final String allowLocalRequestsFromWebHooksAndServices) {
        this.allowLocalRequestsFromWebHooksAndServices = allowLocalRequestsFromWebHooksAndServices;
        return this;
    }

    public GitLabApplicationSettingAllowBuilder allowLocalRequestsFromSystemHooks(final String allowLocalRequestsFromSystemHooks) {
        this.allowLocalRequestsFromSystemHooks = allowLocalRequestsFromSystemHooks;
        return this;
    }

    public GitLabApplicationSettingAllowBuilder allowPossibleSpam(final String allowPossibleSpam) {
        this.allowPossibleSpam = allowPossibleSpam;
        return this;
    }

    public GitLabApplicationSettingAllowBuilder allowBypassPlaceholderConfirmation(final String allowBypassPlaceholderConfirmation) {
        this.allowBypassPlaceholderConfirmation = allowBypassPlaceholderConfirmation;
        return this;
    }

    public GitLabApplicationSettingAllowBuilder allowContributionMappingToAdmins(final String allowContributionMappingToAdmins) {
        this.allowContributionMappingToAdmins = allowContributionMappingToAdmins;
        return this;
    }

    public GitLabApplicationSettingAllowBuilder allowS3CompatibleStorageForOfflineTransfer(final String allowS3CompatibleStorageForOfflineTransfer) {
        this.allowS3CompatibleStorageForOfflineTransfer = allowS3CompatibleStorageForOfflineTransfer;
        return this;
    }

    public GitLabApplicationSettingAllowBuilder allowApplicationDefaultCredentialsForOfflineTransfer(final String allowApplicationDefaultCredentialsForOfflineTransfer) {
        this.allowApplicationDefaultCredentialsForOfflineTransfer = allowApplicationDefaultCredentialsForOfflineTransfer;
        return this;
    }

    public GitLabApplicationSettingAllowBuilder allowRunnerRegistrationToken(final String allowRunnerRegistrationToken) {
        this.allowRunnerRegistrationToken = allowRunnerRegistrationToken;
        return this;
    }

    public GitLabApplicationSettingAllowBuilder allowAccountDeletion(final String allowAccountDeletion) {
        this.allowAccountDeletion = allowAccountDeletion;
        return this;
    }

    public GitLabApplicationSettingAllowBuilder allowProjectCreationForGuestAndBelow(final String allowProjectCreationForGuestAndBelow) {
        this.allowProjectCreationForGuestAndBelow = allowProjectCreationForGuestAndBelow;
        return this;
    }

    public GitLabApplicationSettingAllowBuilder allowAllIntegrations(final String allowAllIntegrations) {
        this.allowAllIntegrations = allowAllIntegrations;
        return this;
    }

    public GitLabApplicationSettingAllowBuilder allowGroupOwnersToManageLdap(final String allowGroupOwnersToManageLdap) {
        this.allowGroupOwnersToManageLdap = allowGroupOwnersToManageLdap;
        return this;
    }

    public GitLabApplicationSettingAllowBuilder allowDeployTokensAndKeysWithExternalAuthn(final String allowDeployTokensAndKeysWithExternalAuthn) {
        this.allowDeployTokensAndKeysWithExternalAuthn = allowDeployTokensAndKeysWithExternalAuthn;
        return this;
    }

    public GitLabApplicationSettingAllowBuilder allowLocalRequestsFromHooksAndServices(final String allowLocalRequestsFromHooksAndServices) {
        this.allowLocalRequestsFromHooksAndServices = allowLocalRequestsFromHooksAndServices;
        return this;
    }

    public GitLabApplicationSettingAllowBuilder allowTopLevelGroupOwnersToCreateServiceAccounts(final String allowTopLevelGroupOwnersToCreateServiceAccounts) {
        this.allowTopLevelGroupOwnersToCreateServiceAccounts = allowTopLevelGroupOwnersToCreateServiceAccounts;
        return this;
    }

    public GitLabApplicationSettingAllow build() {
        return new GitLabApplicationSettingAllow(allowLocalRequestsFromWebHooksAndServices, allowLocalRequestsFromSystemHooks, allowPossibleSpam, allowBypassPlaceholderConfirmation, allowContributionMappingToAdmins, allowS3CompatibleStorageForOfflineTransfer, allowApplicationDefaultCredentialsForOfflineTransfer, allowRunnerRegistrationToken, allowAccountDeletion, allowProjectCreationForGuestAndBelow, allowAllIntegrations, allowGroupOwnersToManageLdap, allowDeployTokensAndKeysWithExternalAuthn, allowLocalRequestsFromHooksAndServices, allowTopLevelGroupOwnersToCreateServiceAccounts);
    }
}
