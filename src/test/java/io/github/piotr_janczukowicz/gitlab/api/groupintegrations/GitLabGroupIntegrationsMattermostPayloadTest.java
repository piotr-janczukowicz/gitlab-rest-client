package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupIntegrationsMattermostPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenWebhookIsNull() {
        final GitLabGroupIntegrationsMattermostPayloadBuilder builder =
                GitLabGroupIntegrationsMattermostPayloadBuilder.builder(
                                GroupIntegrationsCatalogFixtures.groupIntegrationsMattermostPayload())
                        .webhook(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("webhook");
    }
}
