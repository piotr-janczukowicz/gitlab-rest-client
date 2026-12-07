package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayloadTest {

    private static GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayloadBuilder valid() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayloadBuilder.builder(
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().body(null).resolved(null),
                        "exactly one of body or resolved is required"),
                Arguments.of(
                        "body and resolved are given",
                        valid().body("item").resolved(true),
                        "exactly one of body or resolved is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name,
            final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayloadBuilder builder,
            final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of("only body is given", valid().body("item").resolved(null)),
                Arguments.of("only resolved is given", valid().body(null).resolved(true)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name,
            final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
