package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectIntegrationsYoutrackServicePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectUrlIsNull() {
        final GitLabProjectIntegrationsYoutrackServicePayloadBuilder builder =
                GitLabProjectIntegrationsYoutrackServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsYoutrackServicePayload())
                        .projectUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectUrl");
    }

    @Test
    void constructor_shouldRefuseNull_whenIssuesUrlIsNull() {
        final GitLabProjectIntegrationsYoutrackServicePayloadBuilder builder =
                GitLabProjectIntegrationsYoutrackServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsYoutrackServicePayload())
                        .issuesUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issuesUrl");
    }
}
