package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayloadTest {

    private static GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayloadBuilder valid() {
        return GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayloadBuilder.builder(
                ProjectsCatalogFixtures.projectSetExperimentTagMlMlflowApiMlflowExperimentPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("experimentId", valid().experimentId(null)),
                Arguments.of("key", valid().key(null)),
                Arguments.of("value", valid().value(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component,
            final GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenValueIsACredential() {
        final GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayload value =
                GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectSetExperimentTagMlMlflowApiMlflowExperimentPayload())
                        .value("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("value=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.value()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
