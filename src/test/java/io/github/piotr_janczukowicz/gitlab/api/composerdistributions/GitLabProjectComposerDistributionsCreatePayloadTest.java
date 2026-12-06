package io.github.piotr_janczukowicz.gitlab.api.composerdistributions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectComposerDistributionsCreatePayloadTest {

    private static GitLabProjectComposerDistributionsCreatePayloadBuilder valid() {
        return GitLabProjectComposerDistributionsCreatePayloadBuilder.builder(
                ComposerDistributionsCatalogFixtures.projectComposerDistributionsCreatePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().branch(null).tag(null),
                        "exactly one of branch or tag is required"),
                Arguments.of(
                        "branch and tag are given",
                        valid().branch("item").tag("item"),
                        "exactly one of branch or tag is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name,
            final GitLabProjectComposerDistributionsCreatePayloadBuilder builder,
            final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of("only branch is given", valid().branch("item").tag(null)),
                Arguments.of("only tag is given", valid().branch(null).tag("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectComposerDistributionsCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
