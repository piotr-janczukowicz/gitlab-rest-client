package io.github.piotr_janczukowicz.gitlab.api.jiraforgeinstallation;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class JiraForgeInstallationCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenJiraForgeInstallationUpdateInstallationPayloadIsCopied() {
        final GitLabJiraForgeInstallationUpdateInstallationPayload fixture =
                JiraForgeInstallationCatalogFixtures.jiraForgeInstallationUpdateInstallationPayload();

        assertThat(GitLabJiraForgeInstallationUpdateInstallationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
