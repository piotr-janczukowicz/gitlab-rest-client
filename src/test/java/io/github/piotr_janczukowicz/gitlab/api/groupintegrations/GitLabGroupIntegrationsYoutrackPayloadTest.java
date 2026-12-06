package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupIntegrationsYoutrackPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectUrlIsNull() {
        final GitLabGroupIntegrationsYoutrackPayloadBuilder builder =
                GitLabGroupIntegrationsYoutrackPayloadBuilder.builder(
                                GroupIntegrationsCatalogFixtures.groupIntegrationsYoutrackPayload())
                        .projectUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectUrl");
    }

    @Test
    void constructor_shouldRefuseNull_whenIssuesUrlIsNull() {
        final GitLabGroupIntegrationsYoutrackPayloadBuilder builder =
                GitLabGroupIntegrationsYoutrackPayloadBuilder.builder(
                                GroupIntegrationsCatalogFixtures.groupIntegrationsYoutrackPayload())
                        .issuesUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issuesUrl");
    }
}
