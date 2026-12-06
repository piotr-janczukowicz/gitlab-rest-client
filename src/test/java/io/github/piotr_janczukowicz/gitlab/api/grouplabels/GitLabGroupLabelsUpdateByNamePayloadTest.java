package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabGroupLabelsUpdateByNamePayloadTest {

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabGroupLabelsUpdateByNamePayloadBuilder builder = GitLabGroupLabelsUpdateByNamePayloadBuilder.builder(
                        GroupLabelsCatalogFixtures.groupLabelsUpdateByNamePayload())
                .newName(null)
                .color(null)
                .description(null)
                .archived(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of newName, color, description or archived is required");
    }

    private static GitLabGroupLabelsUpdateByNamePayloadBuilder valid() {
        return GitLabGroupLabelsUpdateByNamePayloadBuilder.builder(
                GroupLabelsCatalogFixtures.groupLabelsUpdateByNamePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only new name is given",
                        valid().newName("item").color(null).description(null).archived(null)),
                Arguments.of(
                        "only color is given",
                        valid().newName(null).color("item").description(null).archived(null)),
                Arguments.of(
                        "only description is given",
                        valid().newName(null).color(null).description("item").archived(null)),
                Arguments.of(
                        "only archived is given",
                        valid().newName(null).color(null).description(null).archived(true)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabGroupLabelsUpdateByNamePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
