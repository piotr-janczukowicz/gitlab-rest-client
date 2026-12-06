package io.github.piotr_janczukowicz.gitlab.api.jiraforgeinstallation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabJiraForgeInstallationUpdateInstallationPayloadTest {

    @Test
    void constructor_shouldRefuse_whenInstanceUrlIsTooLong() {
        final GitLabJiraForgeInstallationUpdateInstallationPayloadBuilder builder =
                GitLabJiraForgeInstallationUpdateInstallationPayloadBuilder.builder(
                                JiraForgeInstallationCatalogFixtures.jiraForgeInstallationUpdateInstallationPayload())
                        .instanceUrl("x".repeat(1025));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenInstanceUrlHasTheMaximumLength() {
        final GitLabJiraForgeInstallationUpdateInstallationPayloadBuilder builder =
                GitLabJiraForgeInstallationUpdateInstallationPayloadBuilder.builder(
                                JiraForgeInstallationCatalogFixtures.jiraForgeInstallationUpdateInstallationPayload())
                        .instanceUrl("x".repeat(1024));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
