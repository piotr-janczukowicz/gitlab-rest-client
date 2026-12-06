package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IntegrationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectGoogleCloudArtifactRegistryPayloadIsCopied() {
        final GitLabProjectGoogleCloudArtifactRegistryPayload fixture =
                IntegrationsCatalogFixtures.projectGoogleCloudArtifactRegistryPayload();

        assertThat(GitLabProjectGoogleCloudArtifactRegistryPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGoogleCloudWorkloadIdentityFederationPayloadIsCopied() {
        final GitLabProjectGoogleCloudWorkloadIdentityFederationPayload fixture =
                IntegrationsCatalogFixtures.projectGoogleCloudWorkloadIdentityFederationPayload();

        assertThat(GitLabProjectGoogleCloudWorkloadIdentityFederationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsAppleAppStorePayloadIsCopied() {
        final GitLabProjectIntegrationsAppleAppStorePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsAppleAppStorePayload();

        assertThat(GitLabProjectIntegrationsAppleAppStorePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsAppleAppStoreServicePayloadIsCopied() {
        final GitLabProjectIntegrationsAppleAppStoreServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsAppleAppStoreServicePayload();

        assertThat(GitLabProjectIntegrationsAppleAppStoreServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsAsanaPayloadIsCopied() {
        final GitLabProjectIntegrationsAsanaPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsAsanaPayload();

        assertThat(GitLabProjectIntegrationsAsanaPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsAsanaServicePayloadIsCopied() {
        final GitLabProjectIntegrationsAsanaServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsAsanaServicePayload();

        assertThat(GitLabProjectIntegrationsAsanaServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsAssemblaPayloadIsCopied() {
        final GitLabProjectIntegrationsAssemblaPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsAssemblaPayload();

        assertThat(GitLabProjectIntegrationsAssemblaPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsAssemblaServicePayloadIsCopied() {
        final GitLabProjectIntegrationsAssemblaServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsAssemblaServicePayload();

        assertThat(GitLabProjectIntegrationsAssemblaServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsBambooPayloadIsCopied() {
        final GitLabProjectIntegrationsBambooPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsBambooPayload();

        assertThat(GitLabProjectIntegrationsBambooPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsBambooServicePayloadIsCopied() {
        final GitLabProjectIntegrationsBambooServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsBambooServicePayload();

        assertThat(GitLabProjectIntegrationsBambooServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsBugzillaPayloadIsCopied() {
        final GitLabProjectIntegrationsBugzillaPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsBugzillaPayload();

        assertThat(GitLabProjectIntegrationsBugzillaPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsBugzillaServicePayloadIsCopied() {
        final GitLabProjectIntegrationsBugzillaServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsBugzillaServicePayload();

        assertThat(GitLabProjectIntegrationsBugzillaServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsBuildkitePayloadIsCopied() {
        final GitLabProjectIntegrationsBuildkitePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsBuildkitePayload();

        assertThat(GitLabProjectIntegrationsBuildkitePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsBuildkiteServicePayloadIsCopied() {
        final GitLabProjectIntegrationsBuildkiteServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsBuildkiteServicePayload();

        assertThat(GitLabProjectIntegrationsBuildkiteServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsCampfirePayloadIsCopied() {
        final GitLabProjectIntegrationsCampfirePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsCampfirePayload();

        assertThat(GitLabProjectIntegrationsCampfirePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsCampfireServicePayloadIsCopied() {
        final GitLabProjectIntegrationsCampfireServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsCampfireServicePayload();

        assertThat(GitLabProjectIntegrationsCampfireServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsClickupPayloadIsCopied() {
        final GitLabProjectIntegrationsClickupPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsClickupPayload();

        assertThat(GitLabProjectIntegrationsClickupPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsClickupServicePayloadIsCopied() {
        final GitLabProjectIntegrationsClickupServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsClickupServicePayload();

        assertThat(GitLabProjectIntegrationsClickupServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsConfluencePayloadIsCopied() {
        final GitLabProjectIntegrationsConfluencePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsConfluencePayload();

        assertThat(GitLabProjectIntegrationsConfluencePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsConfluenceServicePayloadIsCopied() {
        final GitLabProjectIntegrationsConfluenceServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsConfluenceServicePayload();

        assertThat(GitLabProjectIntegrationsConfluenceServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsCreateSlackEventPayloadIsCopied() {
        final GitLabProjectIntegrationsCreateSlackEventPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsCreateSlackEventPayload();

        assertThat(GitLabProjectIntegrationsCreateSlackEventPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsCustomIssueTrackerPayloadIsCopied() {
        final GitLabProjectIntegrationsCustomIssueTrackerPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsCustomIssueTrackerPayload();

        assertThat(GitLabProjectIntegrationsCustomIssueTrackerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsCustomIssueTrackerServicePayloadIsCopied() {
        final GitLabProjectIntegrationsCustomIssueTrackerServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsCustomIssueTrackerServicePayload();

        assertThat(GitLabProjectIntegrationsCustomIssueTrackerServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsDatadogPayloadIsCopied() {
        final GitLabProjectIntegrationsDatadogPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsDatadogPayload();

        assertThat(GitLabProjectIntegrationsDatadogPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsDatadogServicePayloadIsCopied() {
        final GitLabProjectIntegrationsDatadogServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsDatadogServicePayload();

        assertThat(GitLabProjectIntegrationsDatadogServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsDiffblueCoverPayloadIsCopied() {
        final GitLabProjectIntegrationsDiffblueCoverPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsDiffblueCoverPayload();

        assertThat(GitLabProjectIntegrationsDiffblueCoverPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsDiffblueCoverServicePayloadIsCopied() {
        final GitLabProjectIntegrationsDiffblueCoverServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsDiffblueCoverServicePayload();

        assertThat(GitLabProjectIntegrationsDiffblueCoverServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsDiscordPayloadIsCopied() {
        final GitLabProjectIntegrationsDiscordPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsDiscordPayload();

        assertThat(GitLabProjectIntegrationsDiscordPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsDiscordServicePayloadIsCopied() {
        final GitLabProjectIntegrationsDiscordServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsDiscordServicePayload();

        assertThat(GitLabProjectIntegrationsDiscordServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsDroneCiPayloadIsCopied() {
        final GitLabProjectIntegrationsDroneCiPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsDroneCiPayload();

        assertThat(GitLabProjectIntegrationsDroneCiPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsDroneCiServicePayloadIsCopied() {
        final GitLabProjectIntegrationsDroneCiServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsDroneCiServicePayload();

        assertThat(GitLabProjectIntegrationsDroneCiServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsEmailsOnPushPayloadIsCopied() {
        final GitLabProjectIntegrationsEmailsOnPushPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsEmailsOnPushPayload();

        assertThat(GitLabProjectIntegrationsEmailsOnPushPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsEmailsOnPushServicePayloadIsCopied() {
        final GitLabProjectIntegrationsEmailsOnPushServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsEmailsOnPushServicePayload();

        assertThat(GitLabProjectIntegrationsEmailsOnPushServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsEwmPayloadIsCopied() {
        final GitLabProjectIntegrationsEwmPayload fixture = IntegrationsCatalogFixtures.projectIntegrationsEwmPayload();

        assertThat(GitLabProjectIntegrationsEwmPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsEwmServicePayloadIsCopied() {
        final GitLabProjectIntegrationsEwmServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsEwmServicePayload();

        assertThat(GitLabProjectIntegrationsEwmServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsExternalWikiPayloadIsCopied() {
        final GitLabProjectIntegrationsExternalWikiPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsExternalWikiPayload();

        assertThat(GitLabProjectIntegrationsExternalWikiPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsExternalWikiServicePayloadIsCopied() {
        final GitLabProjectIntegrationsExternalWikiServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsExternalWikiServicePayload();

        assertThat(GitLabProjectIntegrationsExternalWikiServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsGitGuardianPayloadIsCopied() {
        final GitLabProjectIntegrationsGitGuardianPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsGitGuardianPayload();

        assertThat(GitLabProjectIntegrationsGitGuardianPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsGitGuardianServicePayloadIsCopied() {
        final GitLabProjectIntegrationsGitGuardianServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsGitGuardianServicePayload();

        assertThat(GitLabProjectIntegrationsGitGuardianServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsGithubPayloadIsCopied() {
        final GitLabProjectIntegrationsGithubPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsGithubPayload();

        assertThat(GitLabProjectIntegrationsGithubPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsGithubServicePayloadIsCopied() {
        final GitLabProjectIntegrationsGithubServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsGithubServicePayload();

        assertThat(GitLabProjectIntegrationsGithubServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsGitlabSlackApplicationPayloadIsCopied() {
        final GitLabProjectIntegrationsGitlabSlackApplicationPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsGitlabSlackApplicationPayload();

        assertThat(GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsGitlabSlackApplicationServicePayloadIsCopied() {
        final GitLabProjectIntegrationsGitlabSlackApplicationServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsGitlabSlackApplicationServicePayload();

        assertThat(GitLabProjectIntegrationsGitlabSlackApplicationServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsGooglePlayPayloadIsCopied() {
        final GitLabProjectIntegrationsGooglePlayPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsGooglePlayPayload();

        assertThat(GitLabProjectIntegrationsGooglePlayPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsGooglePlayServicePayloadIsCopied() {
        final GitLabProjectIntegrationsGooglePlayServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsGooglePlayServicePayload();

        assertThat(GitLabProjectIntegrationsGooglePlayServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsHangoutsChatPayloadIsCopied() {
        final GitLabProjectIntegrationsHangoutsChatPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsHangoutsChatPayload();

        assertThat(GitLabProjectIntegrationsHangoutsChatPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsHangoutsChatServicePayloadIsCopied() {
        final GitLabProjectIntegrationsHangoutsChatServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsHangoutsChatServicePayload();

        assertThat(GitLabProjectIntegrationsHangoutsChatServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsHarborPayloadIsCopied() {
        final GitLabProjectIntegrationsHarborPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsHarborPayload();

        assertThat(GitLabProjectIntegrationsHarborPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsHarborServicePayloadIsCopied() {
        final GitLabProjectIntegrationsHarborServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsHarborServicePayload();

        assertThat(GitLabProjectIntegrationsHarborServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsIrkerPayloadIsCopied() {
        final GitLabProjectIntegrationsIrkerPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsIrkerPayload();

        assertThat(GitLabProjectIntegrationsIrkerPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsIrkerServicePayloadIsCopied() {
        final GitLabProjectIntegrationsIrkerServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsIrkerServicePayload();

        assertThat(GitLabProjectIntegrationsIrkerServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsJenkinsPayloadIsCopied() {
        final GitLabProjectIntegrationsJenkinsPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsJenkinsPayload();

        assertThat(GitLabProjectIntegrationsJenkinsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsJenkinsServicePayloadIsCopied() {
        final GitLabProjectIntegrationsJenkinsServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsJenkinsServicePayload();

        assertThat(GitLabProjectIntegrationsJenkinsServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsJiraCloudAppPayloadIsCopied() {
        final GitLabProjectIntegrationsJiraCloudAppPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsJiraCloudAppPayload();

        assertThat(GitLabProjectIntegrationsJiraCloudAppPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsJiraCloudAppServicePayloadIsCopied() {
        final GitLabProjectIntegrationsJiraCloudAppServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsJiraCloudAppServicePayload();

        assertThat(GitLabProjectIntegrationsJiraCloudAppServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsJiraPayloadIsCopied() {
        final GitLabProjectIntegrationsJiraPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsJiraPayload();

        assertThat(GitLabProjectIntegrationsJiraPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsJiraServicePayloadIsCopied() {
        final GitLabProjectIntegrationsJiraServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsJiraServicePayload();

        assertThat(GitLabProjectIntegrationsJiraServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsLinearPayloadIsCopied() {
        final GitLabProjectIntegrationsLinearPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsLinearPayload();

        assertThat(GitLabProjectIntegrationsLinearPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsLinearServicePayloadIsCopied() {
        final GitLabProjectIntegrationsLinearServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsLinearServicePayload();

        assertThat(GitLabProjectIntegrationsLinearServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsMatrixPayloadIsCopied() {
        final GitLabProjectIntegrationsMatrixPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsMatrixPayload();

        assertThat(GitLabProjectIntegrationsMatrixPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsMatrixServicePayloadIsCopied() {
        final GitLabProjectIntegrationsMatrixServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsMatrixServicePayload();

        assertThat(GitLabProjectIntegrationsMatrixServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsMattermostPayloadIsCopied() {
        final GitLabProjectIntegrationsMattermostPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsMattermostPayload();

        assertThat(GitLabProjectIntegrationsMattermostPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsMattermostServicePayloadIsCopied() {
        final GitLabProjectIntegrationsMattermostServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsMattermostServicePayload();

        assertThat(GitLabProjectIntegrationsMattermostServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsMattermostSlashCommandsPayloadIsCopied() {
        final GitLabProjectIntegrationsMattermostSlashCommandsPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsMattermostSlashCommandsPayload();

        assertThat(GitLabProjectIntegrationsMattermostSlashCommandsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsMattermostSlashCommandsServicePayloadIsCopied() {
        final GitLabProjectIntegrationsMattermostSlashCommandsServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsMattermostSlashCommandsServicePayload();

        assertThat(GitLabProjectIntegrationsMattermostSlashCommandsServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsMicrosoftTeamsPayloadIsCopied() {
        final GitLabProjectIntegrationsMicrosoftTeamsPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsMicrosoftTeamsPayload();

        assertThat(GitLabProjectIntegrationsMicrosoftTeamsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsMicrosoftTeamsServicePayloadIsCopied() {
        final GitLabProjectIntegrationsMicrosoftTeamsServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsMicrosoftTeamsServicePayload();

        assertThat(GitLabProjectIntegrationsMicrosoftTeamsServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsMockCiPayloadIsCopied() {
        final GitLabProjectIntegrationsMockCiPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsMockCiPayload();

        assertThat(GitLabProjectIntegrationsMockCiPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsMockCiServicePayloadIsCopied() {
        final GitLabProjectIntegrationsMockCiServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsMockCiServicePayload();

        assertThat(GitLabProjectIntegrationsMockCiServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsMockMonitoringPayloadIsCopied() {
        final GitLabProjectIntegrationsMockMonitoringPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsMockMonitoringPayload();

        assertThat(GitLabProjectIntegrationsMockMonitoringPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsMockMonitoringServicePayloadIsCopied() {
        final GitLabProjectIntegrationsMockMonitoringServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsMockMonitoringServicePayload();

        assertThat(GitLabProjectIntegrationsMockMonitoringServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsPackagistPayloadIsCopied() {
        final GitLabProjectIntegrationsPackagistPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsPackagistPayload();

        assertThat(GitLabProjectIntegrationsPackagistPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsPackagistServicePayloadIsCopied() {
        final GitLabProjectIntegrationsPackagistServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsPackagistServicePayload();

        assertThat(GitLabProjectIntegrationsPackagistServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsPhorgePayloadIsCopied() {
        final GitLabProjectIntegrationsPhorgePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsPhorgePayload();

        assertThat(GitLabProjectIntegrationsPhorgePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsPhorgeServicePayloadIsCopied() {
        final GitLabProjectIntegrationsPhorgeServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsPhorgeServicePayload();

        assertThat(GitLabProjectIntegrationsPhorgeServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsPipelinesEmailPayloadIsCopied() {
        final GitLabProjectIntegrationsPipelinesEmailPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsPipelinesEmailPayload();

        assertThat(GitLabProjectIntegrationsPipelinesEmailPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsPipelinesEmailServicePayloadIsCopied() {
        final GitLabProjectIntegrationsPipelinesEmailServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsPipelinesEmailServicePayload();

        assertThat(GitLabProjectIntegrationsPipelinesEmailServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsPivotaltrackerPayloadIsCopied() {
        final GitLabProjectIntegrationsPivotaltrackerPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsPivotaltrackerPayload();

        assertThat(GitLabProjectIntegrationsPivotaltrackerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsPivotaltrackerServicePayloadIsCopied() {
        final GitLabProjectIntegrationsPivotaltrackerServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsPivotaltrackerServicePayload();

        assertThat(GitLabProjectIntegrationsPivotaltrackerServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsPumblePayloadIsCopied() {
        final GitLabProjectIntegrationsPumblePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsPumblePayload();

        assertThat(GitLabProjectIntegrationsPumblePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsPumbleServicePayloadIsCopied() {
        final GitLabProjectIntegrationsPumbleServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsPumbleServicePayload();

        assertThat(GitLabProjectIntegrationsPumbleServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsPushoverPayloadIsCopied() {
        final GitLabProjectIntegrationsPushoverPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsPushoverPayload();

        assertThat(GitLabProjectIntegrationsPushoverPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsPushoverServicePayloadIsCopied() {
        final GitLabProjectIntegrationsPushoverServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsPushoverServicePayload();

        assertThat(GitLabProjectIntegrationsPushoverServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsRedminePayloadIsCopied() {
        final GitLabProjectIntegrationsRedminePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsRedminePayload();

        assertThat(GitLabProjectIntegrationsRedminePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsRedmineServicePayloadIsCopied() {
        final GitLabProjectIntegrationsRedmineServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsRedmineServicePayload();

        assertThat(GitLabProjectIntegrationsRedmineServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsSlackPayloadIsCopied() {
        final GitLabProjectIntegrationsSlackPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsSlackPayload();

        assertThat(GitLabProjectIntegrationsSlackPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsSlackServicePayloadIsCopied() {
        final GitLabProjectIntegrationsSlackServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsSlackServicePayload();

        assertThat(GitLabProjectIntegrationsSlackServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsSquashTmPayloadIsCopied() {
        final GitLabProjectIntegrationsSquashTmPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsSquashTmPayload();

        assertThat(GitLabProjectIntegrationsSquashTmPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsSquashTmServicePayloadIsCopied() {
        final GitLabProjectIntegrationsSquashTmServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsSquashTmServicePayload();

        assertThat(GitLabProjectIntegrationsSquashTmServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsTeamcityPayloadIsCopied() {
        final GitLabProjectIntegrationsTeamcityPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsTeamcityPayload();

        assertThat(GitLabProjectIntegrationsTeamcityPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsTeamcityServicePayloadIsCopied() {
        final GitLabProjectIntegrationsTeamcityServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsTeamcityServicePayload();

        assertThat(GitLabProjectIntegrationsTeamcityServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsTelegramPayloadIsCopied() {
        final GitLabProjectIntegrationsTelegramPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsTelegramPayload();

        assertThat(GitLabProjectIntegrationsTelegramPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsTelegramServicePayloadIsCopied() {
        final GitLabProjectIntegrationsTelegramServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsTelegramServicePayload();

        assertThat(GitLabProjectIntegrationsTelegramServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsTriggerMattermostSlashCommandPayloadIsCopied() {
        final GitLabProjectIntegrationsTriggerMattermostSlashCommandPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsTriggerMattermostSlashCommandPayload();

        assertThat(GitLabProjectIntegrationsTriggerMattermostSlashCommandPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsTriggerServicesMattermostSlashCommandPayloadIsCopied() {
        final GitLabProjectIntegrationsTriggerServicesMattermostSlashCommandPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsTriggerServicesMattermostSlashCommandPayload();

        assertThat(GitLabProjectIntegrationsTriggerServicesMattermostSlashCommandPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsTriggerSlackPayloadIsCopied() {
        final GitLabProjectIntegrationsTriggerSlackPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsTriggerSlackPayload();

        assertThat(GitLabProjectIntegrationsTriggerSlackPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsUnifyCircuitPayloadIsCopied() {
        final GitLabProjectIntegrationsUnifyCircuitPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsUnifyCircuitPayload();

        assertThat(GitLabProjectIntegrationsUnifyCircuitPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsUnifyCircuitServicePayloadIsCopied() {
        final GitLabProjectIntegrationsUnifyCircuitServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsUnifyCircuitServicePayload();

        assertThat(GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsWebexTeamsPayloadIsCopied() {
        final GitLabProjectIntegrationsWebexTeamsPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsWebexTeamsPayload();

        assertThat(GitLabProjectIntegrationsWebexTeamsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsWebexTeamsServicePayloadIsCopied() {
        final GitLabProjectIntegrationsWebexTeamsServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsWebexTeamsServicePayload();

        assertThat(GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsWorkdayPayloadIsCopied() {
        final GitLabProjectIntegrationsWorkdayPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsWorkdayPayload();

        assertThat(GitLabProjectIntegrationsWorkdayPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsWorkdayServicePayloadIsCopied() {
        final GitLabProjectIntegrationsWorkdayServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsWorkdayServicePayload();

        assertThat(GitLabProjectIntegrationsWorkdayServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsYoutrackPayloadIsCopied() {
        final GitLabProjectIntegrationsYoutrackPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsYoutrackPayload();

        assertThat(GitLabProjectIntegrationsYoutrackPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsYoutrackServicePayloadIsCopied() {
        final GitLabProjectIntegrationsYoutrackServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsYoutrackServicePayload();

        assertThat(GitLabProjectIntegrationsYoutrackServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsZentaoPayloadIsCopied() {
        final GitLabProjectIntegrationsZentaoPayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsZentaoPayload();

        assertThat(GitLabProjectIntegrationsZentaoPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIntegrationsZentaoServicePayloadIsCopied() {
        final GitLabProjectIntegrationsZentaoServicePayload fixture =
                IntegrationsCatalogFixtures.projectIntegrationsZentaoServicePayload();

        assertThat(GitLabProjectIntegrationsZentaoServicePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectServiceGoogleCloudArtifactRegistryPayloadIsCopied() {
        final GitLabProjectServiceGoogleCloudArtifactRegistryPayload fixture =
                IntegrationsCatalogFixtures.projectServiceGoogleCloudArtifactRegistryPayload();

        assertThat(GitLabProjectServiceGoogleCloudArtifactRegistryPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectServiceGoogleCloudWorkloadIdentityFederationPayloadIsCopied() {
        final GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayload fixture =
                IntegrationsCatalogFixtures.projectServiceGoogleCloudWorkloadIdentityFederationPayload();

        assertThat(GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
