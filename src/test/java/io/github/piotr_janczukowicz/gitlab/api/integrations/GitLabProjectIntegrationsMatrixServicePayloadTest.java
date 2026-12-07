package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectIntegrationsMatrixServicePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTokenIsNull() {
        final GitLabProjectIntegrationsMatrixServicePayloadBuilder builder =
                GitLabProjectIntegrationsMatrixServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsMatrixServicePayload())
                        .token(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("token");
    }

    @Test
    void constructor_shouldRefuseNull_whenRoomIsNull() {
        final GitLabProjectIntegrationsMatrixServicePayloadBuilder builder =
                GitLabProjectIntegrationsMatrixServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsMatrixServicePayload())
                        .room(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("room");
    }

    @Test
    void constructor_shouldLeaveFilterNull_whenFilterIsNull() {
        final GitLabProjectIntegrationsMatrixServicePayload value =
                GitLabProjectIntegrationsMatrixServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsMatrixServicePayload())
                        .filter(null)
                        .build();

        assertThat(value.filter()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenFilterHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabProjectIntegrationsMatrixServicePayload value =
                GitLabProjectIntegrationsMatrixServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsMatrixServicePayload())
                        .filter(values)
                        .build();

        assertThat(value.filter()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyFilter_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabProjectIntegrationsMatrixServicePayload value =
                GitLabProjectIntegrationsMatrixServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsMatrixServicePayload())
                        .filter(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.filter()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabProjectIntegrationsMatrixServicePayload value =
                GitLabProjectIntegrationsMatrixServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsMatrixServicePayload())
                        .token("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("token=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.token()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
