package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupIntegrationsPhorgePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectUrlIsNull() {
        final GitLabGroupIntegrationsPhorgePayloadBuilder builder = GitLabGroupIntegrationsPhorgePayloadBuilder.builder(
                        GroupIntegrationsCatalogFixtures.groupIntegrationsPhorgePayload())
                .projectUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectUrl");
    }

    @Test
    void constructor_shouldRefuseNull_whenIssuesUrlIsNull() {
        final GitLabGroupIntegrationsPhorgePayloadBuilder builder = GitLabGroupIntegrationsPhorgePayloadBuilder.builder(
                        GroupIntegrationsCatalogFixtures.groupIntegrationsPhorgePayload())
                .issuesUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issuesUrl");
    }
}
