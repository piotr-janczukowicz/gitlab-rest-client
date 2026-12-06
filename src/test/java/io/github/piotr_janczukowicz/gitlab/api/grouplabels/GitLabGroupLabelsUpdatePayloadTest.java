package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabGroupLabelsUpdatePayloadTest {

    private static GitLabGroupLabelsUpdatePayloadBuilder valid() {
        return GitLabGroupLabelsUpdatePayloadBuilder.builder(GroupLabelsCatalogFixtures.groupLabelsUpdatePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given in new name group",
                        valid().newName(null).color(null).description(null).archived(null),
                        "at least one of newName, color, description or archived is required"),
                Arguments.of(
                        "no required set is given in label id group",
                        valid().labelId(null).name(null),
                        "exactly one of labelId or name is required"),
                Arguments.of(
                        "label id and name are given in label id group",
                        valid().labelId(3_000_000_000L).name("item"),
                        "exactly one of labelId or name is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabGroupLabelsUpdatePayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only new name is given in new name group",
                        valid().newName("item").color(null).description(null).archived(null)),
                Arguments.of(
                        "only color is given in new name group",
                        valid().newName(null).color("item").description(null).archived(null)),
                Arguments.of(
                        "only description is given in new name group",
                        valid().newName(null).color(null).description("item").archived(null)),
                Arguments.of(
                        "only archived is given in new name group",
                        valid().newName(null).color(null).description(null).archived(true)),
                Arguments.of(
                        "only label id is given in label id group",
                        valid().labelId(3_000_000_000L).name(null)),
                Arguments.of(
                        "only name is given in label id group",
                        valid().labelId(null).name("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabGroupLabelsUpdatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
