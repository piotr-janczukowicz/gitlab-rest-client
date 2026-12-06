package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectMergeRequestsCreateBlockPayloadTest {

    private static GitLabProjectMergeRequestsCreateBlockPayloadBuilder valid() {
        return GitLabProjectMergeRequestsCreateBlockPayloadBuilder.builder(
                MergeRequestsCatalogFixtures.projectMergeRequestsCreateBlockPayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().blockingMergeRequestId(null).blockingMergeRequestIid(null),
                        "exactly one of blockingMergeRequestId or blockingMergeRequestIid is required"),
                Arguments.of(
                        "blocking merge request id and blocking merge request iid are given",
                        valid().blockingMergeRequestId(3_000_000_000L).blockingMergeRequestIid(3_000_000_000L),
                        "exactly one of blockingMergeRequestId or blockingMergeRequestIid is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name,
            final GitLabProjectMergeRequestsCreateBlockPayloadBuilder builder,
            final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only blocking merge request id is given",
                        valid().blockingMergeRequestId(3_000_000_000L).blockingMergeRequestIid(null)),
                Arguments.of(
                        "only blocking merge request iid is given",
                        valid().blockingMergeRequestId(null).blockingMergeRequestIid(3_000_000_000L)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectMergeRequestsCreateBlockPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
