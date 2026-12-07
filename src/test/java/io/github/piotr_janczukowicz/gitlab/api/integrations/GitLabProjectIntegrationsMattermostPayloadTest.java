package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectIntegrationsMattermostPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenWebhookIsNull() {
        final GitLabProjectIntegrationsMattermostPayloadBuilder builder =
                GitLabProjectIntegrationsMattermostPayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsMattermostPayload())
                        .webhook(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("webhook");
    }

    @Test
    void constructor_shouldLeaveFilterNull_whenFilterIsNull() {
        final GitLabProjectIntegrationsMattermostPayload value =
                GitLabProjectIntegrationsMattermostPayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsMattermostPayload())
                        .filter(null)
                        .build();

        assertThat(value.filter()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenFilterHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabProjectIntegrationsMattermostPayload value =
                GitLabProjectIntegrationsMattermostPayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsMattermostPayload())
                        .filter(values)
                        .build();

        assertThat(value.filter()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyFilter_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabProjectIntegrationsMattermostPayload value =
                GitLabProjectIntegrationsMattermostPayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsMattermostPayload())
                        .filter(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.filter()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
