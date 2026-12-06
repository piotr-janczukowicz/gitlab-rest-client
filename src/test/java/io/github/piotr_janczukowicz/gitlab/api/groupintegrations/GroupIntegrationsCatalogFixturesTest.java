package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupIntegrationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupGoogleCloudArtifactRegistryPayloadIsCopied() {
        final GitLabGroupGoogleCloudArtifactRegistryPayload fixture =
                GroupIntegrationsCatalogFixtures.groupGoogleCloudArtifactRegistryPayload();

        assertThat(GitLabGroupGoogleCloudArtifactRegistryPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupGoogleCloudWorkloadIdentityFederationPayloadIsCopied() {
        final GitLabGroupGoogleCloudWorkloadIdentityFederationPayload fixture =
                GroupIntegrationsCatalogFixtures.groupGoogleCloudWorkloadIdentityFederationPayload();

        assertThat(GitLabGroupGoogleCloudWorkloadIdentityFederationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsAppleAppStorePayloadIsCopied() {
        final GitLabGroupIntegrationsAppleAppStorePayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsAppleAppStorePayload();

        assertThat(GitLabGroupIntegrationsAppleAppStorePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsAsanaPayloadIsCopied() {
        final GitLabGroupIntegrationsAsanaPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsAsanaPayload();

        assertThat(GitLabGroupIntegrationsAsanaPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsAssemblaPayloadIsCopied() {
        final GitLabGroupIntegrationsAssemblaPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsAssemblaPayload();

        assertThat(GitLabGroupIntegrationsAssemblaPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsBambooPayloadIsCopied() {
        final GitLabGroupIntegrationsBambooPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsBambooPayload();

        assertThat(GitLabGroupIntegrationsBambooPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsBugzillaPayloadIsCopied() {
        final GitLabGroupIntegrationsBugzillaPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsBugzillaPayload();

        assertThat(GitLabGroupIntegrationsBugzillaPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsBuildkitePayloadIsCopied() {
        final GitLabGroupIntegrationsBuildkitePayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsBuildkitePayload();

        assertThat(GitLabGroupIntegrationsBuildkitePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsCampfirePayloadIsCopied() {
        final GitLabGroupIntegrationsCampfirePayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsCampfirePayload();

        assertThat(GitLabGroupIntegrationsCampfirePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsClickupPayloadIsCopied() {
        final GitLabGroupIntegrationsClickupPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsClickupPayload();

        assertThat(GitLabGroupIntegrationsClickupPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsConfluencePayloadIsCopied() {
        final GitLabGroupIntegrationsConfluencePayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsConfluencePayload();

        assertThat(GitLabGroupIntegrationsConfluencePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsCustomIssueTrackerPayloadIsCopied() {
        final GitLabGroupIntegrationsCustomIssueTrackerPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsCustomIssueTrackerPayload();

        assertThat(GitLabGroupIntegrationsCustomIssueTrackerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsDatadogPayloadIsCopied() {
        final GitLabGroupIntegrationsDatadogPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsDatadogPayload();

        assertThat(GitLabGroupIntegrationsDatadogPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsDiffblueCoverPayloadIsCopied() {
        final GitLabGroupIntegrationsDiffblueCoverPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsDiffblueCoverPayload();

        assertThat(GitLabGroupIntegrationsDiffblueCoverPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsDiscordPayloadIsCopied() {
        final GitLabGroupIntegrationsDiscordPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsDiscordPayload();

        assertThat(GitLabGroupIntegrationsDiscordPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsDroneCiPayloadIsCopied() {
        final GitLabGroupIntegrationsDroneCiPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsDroneCiPayload();

        assertThat(GitLabGroupIntegrationsDroneCiPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsEmailsOnPushPayloadIsCopied() {
        final GitLabGroupIntegrationsEmailsOnPushPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsEmailsOnPushPayload();

        assertThat(GitLabGroupIntegrationsEmailsOnPushPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsEwmPayloadIsCopied() {
        final GitLabGroupIntegrationsEwmPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsEwmPayload();

        assertThat(GitLabGroupIntegrationsEwmPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsExternalWikiPayloadIsCopied() {
        final GitLabGroupIntegrationsExternalWikiPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsExternalWikiPayload();

        assertThat(GitLabGroupIntegrationsExternalWikiPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsGitGuardianPayloadIsCopied() {
        final GitLabGroupIntegrationsGitGuardianPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsGitGuardianPayload();

        assertThat(GitLabGroupIntegrationsGitGuardianPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsGithubPayloadIsCopied() {
        final GitLabGroupIntegrationsGithubPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsGithubPayload();

        assertThat(GitLabGroupIntegrationsGithubPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsGitlabSlackApplicationPayloadIsCopied() {
        final GitLabGroupIntegrationsGitlabSlackApplicationPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsGitlabSlackApplicationPayload();

        assertThat(GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsGooglePlayPayloadIsCopied() {
        final GitLabGroupIntegrationsGooglePlayPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsGooglePlayPayload();

        assertThat(GitLabGroupIntegrationsGooglePlayPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsHangoutsChatPayloadIsCopied() {
        final GitLabGroupIntegrationsHangoutsChatPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsHangoutsChatPayload();

        assertThat(GitLabGroupIntegrationsHangoutsChatPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsHarborPayloadIsCopied() {
        final GitLabGroupIntegrationsHarborPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsHarborPayload();

        assertThat(GitLabGroupIntegrationsHarborPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsIrkerPayloadIsCopied() {
        final GitLabGroupIntegrationsIrkerPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsIrkerPayload();

        assertThat(GitLabGroupIntegrationsIrkerPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsJenkinsPayloadIsCopied() {
        final GitLabGroupIntegrationsJenkinsPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsJenkinsPayload();

        assertThat(GitLabGroupIntegrationsJenkinsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsJiraCloudAppPayloadIsCopied() {
        final GitLabGroupIntegrationsJiraCloudAppPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsJiraCloudAppPayload();

        assertThat(GitLabGroupIntegrationsJiraCloudAppPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsJiraPayloadIsCopied() {
        final GitLabGroupIntegrationsJiraPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsJiraPayload();

        assertThat(GitLabGroupIntegrationsJiraPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsLinearPayloadIsCopied() {
        final GitLabGroupIntegrationsLinearPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsLinearPayload();

        assertThat(GitLabGroupIntegrationsLinearPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsMatrixPayloadIsCopied() {
        final GitLabGroupIntegrationsMatrixPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsMatrixPayload();

        assertThat(GitLabGroupIntegrationsMatrixPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsMattermostPayloadIsCopied() {
        final GitLabGroupIntegrationsMattermostPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsMattermostPayload();

        assertThat(GitLabGroupIntegrationsMattermostPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsMattermostSlashCommandsPayloadIsCopied() {
        final GitLabGroupIntegrationsMattermostSlashCommandsPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsMattermostSlashCommandsPayload();

        assertThat(GitLabGroupIntegrationsMattermostSlashCommandsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsMicrosoftTeamsPayloadIsCopied() {
        final GitLabGroupIntegrationsMicrosoftTeamsPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsMicrosoftTeamsPayload();

        assertThat(GitLabGroupIntegrationsMicrosoftTeamsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsMockCiPayloadIsCopied() {
        final GitLabGroupIntegrationsMockCiPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsMockCiPayload();

        assertThat(GitLabGroupIntegrationsMockCiPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsMockMonitoringPayloadIsCopied() {
        final GitLabGroupIntegrationsMockMonitoringPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsMockMonitoringPayload();

        assertThat(GitLabGroupIntegrationsMockMonitoringPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsPackagistPayloadIsCopied() {
        final GitLabGroupIntegrationsPackagistPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsPackagistPayload();

        assertThat(GitLabGroupIntegrationsPackagistPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsPhorgePayloadIsCopied() {
        final GitLabGroupIntegrationsPhorgePayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsPhorgePayload();

        assertThat(GitLabGroupIntegrationsPhorgePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsPipelinesEmailPayloadIsCopied() {
        final GitLabGroupIntegrationsPipelinesEmailPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsPipelinesEmailPayload();

        assertThat(GitLabGroupIntegrationsPipelinesEmailPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsPivotaltrackerPayloadIsCopied() {
        final GitLabGroupIntegrationsPivotaltrackerPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsPivotaltrackerPayload();

        assertThat(GitLabGroupIntegrationsPivotaltrackerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsPumblePayloadIsCopied() {
        final GitLabGroupIntegrationsPumblePayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsPumblePayload();

        assertThat(GitLabGroupIntegrationsPumblePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsPushoverPayloadIsCopied() {
        final GitLabGroupIntegrationsPushoverPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsPushoverPayload();

        assertThat(GitLabGroupIntegrationsPushoverPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsRedminePayloadIsCopied() {
        final GitLabGroupIntegrationsRedminePayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsRedminePayload();

        assertThat(GitLabGroupIntegrationsRedminePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsSlackPayloadIsCopied() {
        final GitLabGroupIntegrationsSlackPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsSlackPayload();

        assertThat(GitLabGroupIntegrationsSlackPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsSquashTmPayloadIsCopied() {
        final GitLabGroupIntegrationsSquashTmPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsSquashTmPayload();

        assertThat(GitLabGroupIntegrationsSquashTmPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsTeamcityPayloadIsCopied() {
        final GitLabGroupIntegrationsTeamcityPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsTeamcityPayload();

        assertThat(GitLabGroupIntegrationsTeamcityPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsTelegramPayloadIsCopied() {
        final GitLabGroupIntegrationsTelegramPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsTelegramPayload();

        assertThat(GitLabGroupIntegrationsTelegramPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsUnifyCircuitPayloadIsCopied() {
        final GitLabGroupIntegrationsUnifyCircuitPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsUnifyCircuitPayload();

        assertThat(GitLabGroupIntegrationsUnifyCircuitPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsWebexTeamsPayloadIsCopied() {
        final GitLabGroupIntegrationsWebexTeamsPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsWebexTeamsPayload();

        assertThat(GitLabGroupIntegrationsWebexTeamsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsWorkdayPayloadIsCopied() {
        final GitLabGroupIntegrationsWorkdayPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsWorkdayPayload();

        assertThat(GitLabGroupIntegrationsWorkdayPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsYoutrackPayloadIsCopied() {
        final GitLabGroupIntegrationsYoutrackPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsYoutrackPayload();

        assertThat(GitLabGroupIntegrationsYoutrackPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIntegrationsZentaoPayloadIsCopied() {
        final GitLabGroupIntegrationsZentaoPayload fixture =
                GroupIntegrationsCatalogFixtures.groupIntegrationsZentaoPayload();

        assertThat(GitLabGroupIntegrationsZentaoPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
