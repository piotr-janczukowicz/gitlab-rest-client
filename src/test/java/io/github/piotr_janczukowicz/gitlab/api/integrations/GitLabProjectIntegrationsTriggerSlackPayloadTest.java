package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectIntegrationsTriggerSlackPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTextIsNull() {
        final GitLabProjectIntegrationsTriggerSlackPayloadBuilder builder =
                GitLabProjectIntegrationsTriggerSlackPayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsTriggerSlackPayload())
                        .text(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("text");
    }
}
