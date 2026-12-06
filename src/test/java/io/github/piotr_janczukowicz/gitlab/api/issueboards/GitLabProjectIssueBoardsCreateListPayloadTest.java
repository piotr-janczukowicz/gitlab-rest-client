package io.github.piotr_janczukowicz.gitlab.api.issueboards;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectIssueBoardsCreateListPayloadTest {

    private static GitLabProjectIssueBoardsCreateListPayloadBuilder valid() {
        return GitLabProjectIssueBoardsCreateListPayloadBuilder.builder(
                IssueBoardsCatalogFixtures.projectIssueBoardsCreateListPayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().labelId(null)
                                .milestoneId(null)
                                .iterationId(null)
                                .assigneeId(null)
                                .statusId(null),
                        "exactly one of labelId, milestoneId, iterationId, assigneeId or statusId is required"),
                Arguments.of(
                        "label id and milestone id are given",
                        valid().labelId(3_000_000_000L)
                                .milestoneId(3_000_000_000L)
                                .iterationId(null)
                                .assigneeId(null)
                                .statusId(null),
                        "exactly one of labelId, milestoneId, iterationId, assigneeId or statusId is required"),
                Arguments.of(
                        "label id and iteration id are given",
                        valid().labelId(3_000_000_000L)
                                .milestoneId(null)
                                .iterationId(3_000_000_000L)
                                .assigneeId(null)
                                .statusId(null),
                        "exactly one of labelId, milestoneId, iterationId, assigneeId or statusId is required"),
                Arguments.of(
                        "label id and assignee id are given",
                        valid().labelId(3_000_000_000L)
                                .milestoneId(null)
                                .iterationId(null)
                                .assigneeId(3_000_000_000L)
                                .statusId(null),
                        "exactly one of labelId, milestoneId, iterationId, assigneeId or statusId is required"),
                Arguments.of(
                        "label id and status id are given",
                        valid().labelId(3_000_000_000L)
                                .milestoneId(null)
                                .iterationId(null)
                                .assigneeId(null)
                                .statusId(3_000_000_000L),
                        "exactly one of labelId, milestoneId, iterationId, assigneeId or statusId is required"),
                Arguments.of(
                        "milestone id and iteration id are given",
                        valid().labelId(null)
                                .milestoneId(3_000_000_000L)
                                .iterationId(3_000_000_000L)
                                .assigneeId(null)
                                .statusId(null),
                        "exactly one of labelId, milestoneId, iterationId, assigneeId or statusId is required"),
                Arguments.of(
                        "milestone id and assignee id are given",
                        valid().labelId(null)
                                .milestoneId(3_000_000_000L)
                                .iterationId(null)
                                .assigneeId(3_000_000_000L)
                                .statusId(null),
                        "exactly one of labelId, milestoneId, iterationId, assigneeId or statusId is required"),
                Arguments.of(
                        "milestone id and status id are given",
                        valid().labelId(null)
                                .milestoneId(3_000_000_000L)
                                .iterationId(null)
                                .assigneeId(null)
                                .statusId(3_000_000_000L),
                        "exactly one of labelId, milestoneId, iterationId, assigneeId or statusId is required"),
                Arguments.of(
                        "iteration id and assignee id are given",
                        valid().labelId(null)
                                .milestoneId(null)
                                .iterationId(3_000_000_000L)
                                .assigneeId(3_000_000_000L)
                                .statusId(null),
                        "exactly one of labelId, milestoneId, iterationId, assigneeId or statusId is required"),
                Arguments.of(
                        "iteration id and status id are given",
                        valid().labelId(null)
                                .milestoneId(null)
                                .iterationId(3_000_000_000L)
                                .assigneeId(null)
                                .statusId(3_000_000_000L),
                        "exactly one of labelId, milestoneId, iterationId, assigneeId or statusId is required"),
                Arguments.of(
                        "assignee id and status id are given",
                        valid().labelId(null)
                                .milestoneId(null)
                                .iterationId(null)
                                .assigneeId(3_000_000_000L)
                                .statusId(3_000_000_000L),
                        "exactly one of labelId, milestoneId, iterationId, assigneeId or statusId is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabProjectIssueBoardsCreateListPayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only label id is given",
                        valid().labelId(3_000_000_000L)
                                .milestoneId(null)
                                .iterationId(null)
                                .assigneeId(null)
                                .statusId(null)),
                Arguments.of(
                        "only milestone id is given",
                        valid().labelId(null)
                                .milestoneId(3_000_000_000L)
                                .iterationId(null)
                                .assigneeId(null)
                                .statusId(null)),
                Arguments.of(
                        "only iteration id is given",
                        valid().labelId(null)
                                .milestoneId(null)
                                .iterationId(3_000_000_000L)
                                .assigneeId(null)
                                .statusId(null)),
                Arguments.of(
                        "only assignee id is given",
                        valid().labelId(null)
                                .milestoneId(null)
                                .iterationId(null)
                                .assigneeId(3_000_000_000L)
                                .statusId(null)),
                Arguments.of(
                        "only status id is given",
                        valid().labelId(null)
                                .milestoneId(null)
                                .iterationId(null)
                                .assigneeId(null)
                                .statusId(3_000_000_000L)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectIssueBoardsCreateListPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
