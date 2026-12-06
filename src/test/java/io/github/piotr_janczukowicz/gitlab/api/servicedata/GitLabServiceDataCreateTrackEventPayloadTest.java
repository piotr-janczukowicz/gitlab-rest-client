package io.github.piotr_janczukowicz.gitlab.api.servicedata;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabServiceDataCreateTrackEventPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEventsIsNull() {
        final GitLabServiceDataCreateTrackEventPayloadBuilder builder =
                GitLabServiceDataCreateTrackEventPayloadBuilder.builder(
                                ServiceDataCatalogFixtures.serviceDataCreateTrackEventPayload())
                        .events(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("events");
    }

    @Test
    void constructor_shouldRefuse_whenEventsHasTooManyItems() {
        final GitLabServiceDataCreateTrackEventPayloadBuilder builder =
                GitLabServiceDataCreateTrackEventPayloadBuilder.builder(
                                ServiceDataCatalogFixtures.serviceDataCreateTrackEventPayload())
                        .events(List.of(
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value"),
                                Map.of("key", "value")));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenEventsHasANullItem() {
        final GitLabServiceDataCreateTrackEventPayloadBuilder builder =
                GitLabServiceDataCreateTrackEventPayloadBuilder.builder(
                                ServiceDataCatalogFixtures.serviceDataCreateTrackEventPayload())
                        .events(Collections.singletonList(null));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("events");
    }

    @Test
    void constructor_shouldCopyEvents_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final List<Map<String, Object>> source = new ArrayList<>(List.of(nested));
        final GitLabServiceDataCreateTrackEventPayload value = GitLabServiceDataCreateTrackEventPayloadBuilder.builder(
                        ServiceDataCatalogFixtures.serviceDataCreateTrackEventPayload())
                .events(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.events()).isEqualTo(List.of(Map.of("key", "value")));
    }
}
