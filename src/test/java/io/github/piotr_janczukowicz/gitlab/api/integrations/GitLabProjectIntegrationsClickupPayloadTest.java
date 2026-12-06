package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectIntegrationsClickupPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectUrlIsNull() {
        final GitLabProjectIntegrationsClickupPayloadBuilder builder =
                GitLabProjectIntegrationsClickupPayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsClickupPayload())
                        .projectUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectUrl");
    }

    @Test
    void constructor_shouldRefuseNull_whenIssuesUrlIsNull() {
        final GitLabProjectIntegrationsClickupPayloadBuilder builder =
                GitLabProjectIntegrationsClickupPayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsClickupPayload())
                        .issuesUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issuesUrl");
    }
}
