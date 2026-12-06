package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateOtherAdditionalBuilder {

    private String cubeApiBaseUrl;
    private String cubeApiKey;
    private String toolApprovalForSessionEnabled;
    private String toolApprovalForSessionAvailability;
    private String foundationalAgentsDefaultEnabled;
    private String foundationalAgentsStatuses;
    private String epicMoveListLimit;
    private String policyStoreExperimentEnabled;
    private String fetchObservabilityAlertsFromCloud;
    private String elasticMigrationWorkerEnabled;
    private String displayGitlabCreditsUserData;
    private String vacProjectIdsRaw;

    private GitLabSettingsUpdateOtherAdditionalBuilder() {}

    public static GitLabSettingsUpdateOtherAdditionalBuilder builder() {
        return new GitLabSettingsUpdateOtherAdditionalBuilder();
    }

    public static GitLabSettingsUpdateOtherAdditionalBuilder builder(final GitLabSettingsUpdateOtherAdditional from) {
        return new GitLabSettingsUpdateOtherAdditionalBuilder()
                .cubeApiBaseUrl(from.cubeApiBaseUrl())
                .cubeApiKey(from.cubeApiKey())
                .toolApprovalForSessionEnabled(from.toolApprovalForSessionEnabled())
                .toolApprovalForSessionAvailability(from.toolApprovalForSessionAvailability())
                .foundationalAgentsDefaultEnabled(from.foundationalAgentsDefaultEnabled())
                .foundationalAgentsStatuses(from.foundationalAgentsStatuses())
                .epicMoveListLimit(from.epicMoveListLimit())
                .policyStoreExperimentEnabled(from.policyStoreExperimentEnabled())
                .fetchObservabilityAlertsFromCloud(from.fetchObservabilityAlertsFromCloud())
                .elasticMigrationWorkerEnabled(from.elasticMigrationWorkerEnabled())
                .displayGitlabCreditsUserData(from.displayGitlabCreditsUserData())
                .vacProjectIdsRaw(from.vacProjectIdsRaw());
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder cubeApiBaseUrl(final String cubeApiBaseUrl) {
        this.cubeApiBaseUrl = cubeApiBaseUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder cubeApiKey(final String cubeApiKey) {
        this.cubeApiKey = cubeApiKey;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder toolApprovalForSessionEnabled(final String toolApprovalForSessionEnabled) {
        this.toolApprovalForSessionEnabled = toolApprovalForSessionEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder toolApprovalForSessionAvailability(final String toolApprovalForSessionAvailability) {
        this.toolApprovalForSessionAvailability = toolApprovalForSessionAvailability;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder foundationalAgentsDefaultEnabled(final String foundationalAgentsDefaultEnabled) {
        this.foundationalAgentsDefaultEnabled = foundationalAgentsDefaultEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder foundationalAgentsStatuses(final String foundationalAgentsStatuses) {
        this.foundationalAgentsStatuses = foundationalAgentsStatuses;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder epicMoveListLimit(final String epicMoveListLimit) {
        this.epicMoveListLimit = epicMoveListLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder policyStoreExperimentEnabled(final String policyStoreExperimentEnabled) {
        this.policyStoreExperimentEnabled = policyStoreExperimentEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder fetchObservabilityAlertsFromCloud(final String fetchObservabilityAlertsFromCloud) {
        this.fetchObservabilityAlertsFromCloud = fetchObservabilityAlertsFromCloud;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder elasticMigrationWorkerEnabled(final String elasticMigrationWorkerEnabled) {
        this.elasticMigrationWorkerEnabled = elasticMigrationWorkerEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder displayGitlabCreditsUserData(final String displayGitlabCreditsUserData) {
        this.displayGitlabCreditsUserData = displayGitlabCreditsUserData;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder vacProjectIdsRaw(final String vacProjectIdsRaw) {
        this.vacProjectIdsRaw = vacProjectIdsRaw;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditional build() {
        return new GitLabSettingsUpdateOtherAdditional(cubeApiBaseUrl, cubeApiKey, toolApprovalForSessionEnabled, toolApprovalForSessionAvailability, foundationalAgentsDefaultEnabled, foundationalAgentsStatuses, epicMoveListLimit, policyStoreExperimentEnabled, fetchObservabilityAlertsFromCloud, elasticMigrationWorkerEnabled, displayGitlabCreditsUserData, vacProjectIdsRaw);
    }
}
