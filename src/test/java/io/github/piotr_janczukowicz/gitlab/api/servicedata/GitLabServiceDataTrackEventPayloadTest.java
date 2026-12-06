package io.github.piotr_janczukowicz.gitlab.api.servicedata;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabServiceDataTrackEventPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEventIsNull() {
        final GitLabServiceDataTrackEventPayloadBuilder builder = GitLabServiceDataTrackEventPayloadBuilder.builder(
                        ServiceDataCatalogFixtures.serviceDataTrackEventPayload())
                .event(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("event");
    }

    @Test
    void constructor_shouldLeaveAdditionalPropertiesNull_whenAdditionalPropertiesIsNull() {
        final GitLabServiceDataTrackEventPayload value = GitLabServiceDataTrackEventPayloadBuilder.builder(
                        ServiceDataCatalogFixtures.serviceDataTrackEventPayload())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabServiceDataTrackEventPayload value = GitLabServiceDataTrackEventPayloadBuilder.builder(
                        ServiceDataCatalogFixtures.serviceDataTrackEventPayload())
                .additionalProperties(values)
                .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabServiceDataTrackEventPayload value = GitLabServiceDataTrackEventPayloadBuilder.builder(
                        ServiceDataCatalogFixtures.serviceDataTrackEventPayload())
                .additionalProperties(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuse_whenProjectIdWithProjectPath() {
        final GitLabServiceDataTrackEventPayloadBuilder builder = GitLabServiceDataTrackEventPayloadBuilder.builder(
                        ServiceDataCatalogFixtures.serviceDataTrackEventPayload())
                .projectId(3_000_000_000L)
                .projectPath("item");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("projectId and projectPath must not both be given");
    }

    private static GitLabServiceDataTrackEventPayloadBuilder valid() {
        return GitLabServiceDataTrackEventPayloadBuilder.builder(
                ServiceDataCatalogFixtures.serviceDataTrackEventPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "project id without project path",
                        valid().projectId(3_000_000_000L).projectPath(null)),
                Arguments.of(
                        "project path without project id",
                        valid().projectId(null).projectPath("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabServiceDataTrackEventPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
