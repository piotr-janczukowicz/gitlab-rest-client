package io.github.piotr_janczukowicz.gitlab.api.labels;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectLabelsUpdateByNamePayloadTest {

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabProjectLabelsUpdateByNamePayloadBuilder builder =
                GitLabProjectLabelsUpdateByNamePayloadBuilder.builder(
                                LabelsCatalogFixtures.projectLabelsUpdateByNamePayload())
                        .newName(null)
                        .color(null)
                        .description(null)
                        .archived(null)
                        .priority(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of newName, color, description, archived or priority is required");
    }

    private static GitLabProjectLabelsUpdateByNamePayloadBuilder valid() {
        return GitLabProjectLabelsUpdateByNamePayloadBuilder.builder(
                LabelsCatalogFixtures.projectLabelsUpdateByNamePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only new name is given",
                        valid().newName("item")
                                .color(null)
                                .description(null)
                                .archived(null)
                                .priority(null)),
                Arguments.of(
                        "only color is given",
                        valid().newName(null)
                                .color("item")
                                .description(null)
                                .archived(null)
                                .priority(null)),
                Arguments.of(
                        "only description is given",
                        valid().newName(null)
                                .color(null)
                                .description("item")
                                .archived(null)
                                .priority(null)),
                Arguments.of(
                        "only archived is given",
                        valid().newName(null)
                                .color(null)
                                .description(null)
                                .archived(true)
                                .priority(null)),
                Arguments.of(
                        "only priority is given",
                        valid().newName(null)
                                .color(null)
                                .description(null)
                                .archived(null)
                                .priority(1)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectLabelsUpdateByNamePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
