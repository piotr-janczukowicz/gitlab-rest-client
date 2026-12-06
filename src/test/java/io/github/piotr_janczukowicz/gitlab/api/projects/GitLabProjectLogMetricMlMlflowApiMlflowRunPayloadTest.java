package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadTest {

    private static GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder valid() {
        return GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder.builder(
                ProjectsCatalogFixtures.projectLogMetricMlMlflowApiMlflowRunPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("runId", valid().runId(null)),
                Arguments.of("key", valid().key(null)),
                Arguments.of("timestamp", valid().timestamp(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenTimestampIsFinerThanItsUnit() {
        final GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder builder =
                GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectLogMetricMlMlflowApiMlflowRunPayload())
                        .timestamp(Instant.ofEpochMilli(0).plusNanos(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTimestampIsAWholeNumberOfItsUnit() {
        final GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder builder =
                GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectLogMetricMlMlflowApiMlflowRunPayload())
                        .timestamp(Instant.ofEpochMilli(0));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
