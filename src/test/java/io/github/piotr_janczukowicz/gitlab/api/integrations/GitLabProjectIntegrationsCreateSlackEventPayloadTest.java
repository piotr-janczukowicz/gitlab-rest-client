package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectIntegrationsCreateSlackEventPayloadTest {

    @Test
    void constructor_shouldLeaveEventNull_whenEventIsNull() {
        final GitLabProjectIntegrationsCreateSlackEventPayload value =
                GitLabProjectIntegrationsCreateSlackEventPayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsCreateSlackEventPayload())
                        .event(null)
                        .build();

        assertThat(value.event()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenEventHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabProjectIntegrationsCreateSlackEventPayload value =
                GitLabProjectIntegrationsCreateSlackEventPayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsCreateSlackEventPayload())
                        .event(values)
                        .build();

        assertThat(value.event()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyEvent_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabProjectIntegrationsCreateSlackEventPayload value =
                GitLabProjectIntegrationsCreateSlackEventPayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsCreateSlackEventPayload())
                        .event(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.event()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuse_whenEventTimeIsFinerThanItsUnit() {
        final GitLabProjectIntegrationsCreateSlackEventPayloadBuilder builder =
                GitLabProjectIntegrationsCreateSlackEventPayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsCreateSlackEventPayload())
                        .eventTime(Instant.ofEpochSecond(0, 1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenEventTimeIsAWholeNumberOfItsUnit() {
        final GitLabProjectIntegrationsCreateSlackEventPayloadBuilder builder =
                GitLabProjectIntegrationsCreateSlackEventPayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsCreateSlackEventPayload())
                        .eventTime(Instant.ofEpochSecond(0));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyAuthedUsers_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectIntegrationsCreateSlackEventPayload value =
                GitLabProjectIntegrationsCreateSlackEventPayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsCreateSlackEventPayload())
                        .authedUsers(source)
                        .build();

        source.clear();

        assertThat(value.authedUsers()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabProjectIntegrationsCreateSlackEventPayload value =
                GitLabProjectIntegrationsCreateSlackEventPayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsCreateSlackEventPayload())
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
