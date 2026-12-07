package io.github.piotr_janczukowicz.gitlab.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectIssuesUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenLockVersionIsBelowTheMinimum() {
        final GitLabProjectIssuesUpdatePayloadBuilder builder = GitLabProjectIssuesUpdatePayloadBuilder.builder(
                        IssuesCatalogFixtures.projectIssuesUpdatePayload())
                .lockVersion(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLockVersionIsTheMinimum() {
        final GitLabProjectIssuesUpdatePayloadBuilder builder = GitLabProjectIssuesUpdatePayloadBuilder.builder(
                        IssuesCatalogFixtures.projectIssuesUpdatePayload())
                .lockVersion(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldAccept_whenLockVersionIsTheMaximum() {
        final GitLabProjectIssuesUpdatePayloadBuilder builder = GitLabProjectIssuesUpdatePayloadBuilder.builder(
                        IssuesCatalogFixtures.projectIssuesUpdatePayload())
                .lockVersion(2_147_483_647);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyAssigneeIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectIssuesUpdatePayload value = GitLabProjectIssuesUpdatePayloadBuilder.builder(
                        IssuesCatalogFixtures.projectIssuesUpdatePayload())
                .title(null)
                .stateEvent(null)
                .description(null)
                .assigneeId(null)
                .milestoneId(null)
                .milestone(null)
                .labels(null)
                .addLabels(null)
                .removeLabels(null)
                .dueDate(null)
                .startDate(null)
                .confidential(null)
                .discussionLocked(null)
                .issueType(null)
                .severity(null)
                .weight(null)
                .epicId(null)
                .epicIid(null)
                .createdAt(null)
                .assigneeIds(source)
                .build();

        source.clear();

        assertThat(value.assigneeIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldRefuse_whenMilestoneIsTooLong() {
        final GitLabProjectIssuesUpdatePayloadBuilder builder = GitLabProjectIssuesUpdatePayloadBuilder.builder(
                        IssuesCatalogFixtures.projectIssuesUpdatePayload())
                .title(null)
                .stateEvent(null)
                .description(null)
                .assigneeIds(null)
                .assigneeId(null)
                .milestoneId(null)
                .labels(null)
                .addLabels(null)
                .removeLabels(null)
                .dueDate(null)
                .startDate(null)
                .confidential(null)
                .discussionLocked(null)
                .issueType(null)
                .severity(null)
                .weight(null)
                .epicId(null)
                .epicIid(null)
                .createdAt(null)
                .milestoneId(null)
                .milestone("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMilestoneHasTheMaximumLength() {
        final GitLabProjectIssuesUpdatePayloadBuilder builder = GitLabProjectIssuesUpdatePayloadBuilder.builder(
                        IssuesCatalogFixtures.projectIssuesUpdatePayload())
                .title(null)
                .stateEvent(null)
                .description(null)
                .assigneeIds(null)
                .assigneeId(null)
                .milestoneId(null)
                .labels(null)
                .addLabels(null)
                .removeLabels(null)
                .dueDate(null)
                .startDate(null)
                .confidential(null)
                .discussionLocked(null)
                .issueType(null)
                .severity(null)
                .weight(null)
                .epicId(null)
                .epicIid(null)
                .createdAt(null)
                .milestoneId(null)
                .milestone("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectIssuesUpdatePayload value = GitLabProjectIssuesUpdatePayloadBuilder.builder(
                        IssuesCatalogFixtures.projectIssuesUpdatePayload())
                .title(null)
                .stateEvent(null)
                .description(null)
                .assigneeIds(null)
                .assigneeId(null)
                .milestoneId(null)
                .milestone(null)
                .addLabels(null)
                .removeLabels(null)
                .dueDate(null)
                .startDate(null)
                .confidential(null)
                .discussionLocked(null)
                .issueType(null)
                .severity(null)
                .weight(null)
                .epicId(null)
                .epicIid(null)
                .createdAt(null)
                .labels(source)
                .build();

        source.clear();

        assertThat(value.labels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyAddLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectIssuesUpdatePayload value = GitLabProjectIssuesUpdatePayloadBuilder.builder(
                        IssuesCatalogFixtures.projectIssuesUpdatePayload())
                .title(null)
                .stateEvent(null)
                .description(null)
                .assigneeIds(null)
                .assigneeId(null)
                .milestoneId(null)
                .milestone(null)
                .labels(null)
                .removeLabels(null)
                .dueDate(null)
                .startDate(null)
                .confidential(null)
                .discussionLocked(null)
                .issueType(null)
                .severity(null)
                .weight(null)
                .epicId(null)
                .epicIid(null)
                .createdAt(null)
                .addLabels(source)
                .build();

        source.clear();

        assertThat(value.addLabels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyRemoveLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectIssuesUpdatePayload value = GitLabProjectIssuesUpdatePayloadBuilder.builder(
                        IssuesCatalogFixtures.projectIssuesUpdatePayload())
                .title(null)
                .stateEvent(null)
                .description(null)
                .assigneeIds(null)
                .assigneeId(null)
                .milestoneId(null)
                .milestone(null)
                .labels(null)
                .addLabels(null)
                .dueDate(null)
                .startDate(null)
                .confidential(null)
                .discussionLocked(null)
                .issueType(null)
                .severity(null)
                .weight(null)
                .epicId(null)
                .epicIid(null)
                .createdAt(null)
                .removeLabels(source)
                .build();

        source.clear();

        assertThat(value.removeLabels()).isEqualTo(List.of("item-0"));
    }

    private static GitLabProjectIssuesUpdatePayloadBuilder valid() {
        return GitLabProjectIssuesUpdatePayloadBuilder.builder(IssuesCatalogFixtures.projectIssuesUpdatePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null),
                        "at least one of title, stateEvent, description, assigneeIds, assigneeId, milestoneId, milestone, labels, addLabels, removeLabels, dueDate, startDate, confidential, discussionLocked, issueType, severity, weight, epicId, epicIid or createdAt is required"),
                Arguments.of(
                        "milestone id with milestone",
                        valid().milestoneId(3_000_000_000L).milestone("item"),
                        "milestoneId and milestone must not both be given"),
                Arguments.of(
                        "epic id with epic iid",
                        valid().epicId(3_000_000_000L).epicIid(3_000_000_000L),
                        "epicId and epicIid must not both be given"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabProjectIssuesUpdatePayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only title is given",
                        valid().title("item")
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only state event is given",
                        valid().title(null)
                                .stateEvent(GitLabProjectIssuesUpdateStateEvent.REOPEN)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only description is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description("item")
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only assignee ids is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(List.of(1L))
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only assignee id is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(3_000_000_000L)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only milestone id is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(3_000_000_000L)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only milestone is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone("item")
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only labels is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(List.of("item-0"))
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only add labels is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(List.of("item-0"))
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only remove labels is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(List.of("item-0"))
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only due date is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(LocalDate.parse("2026-01-01"))
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only start date is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(LocalDate.parse("2026-01-01"))
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only confidential is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(true)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only discussion locked is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(true)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only issue type is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(GitLabProjectIssuesUpdateIssueType.ISSUE)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only severity is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(GitLabProjectIssuesUpdateSeverity.UNKNOWN)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only weight is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(1)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only epic id is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(3_000_000_000L)
                                .epicIid(null)
                                .createdAt(null)),
                Arguments.of(
                        "only epic iid is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(3_000_000_000L)
                                .createdAt(null)),
                Arguments.of(
                        "only created at is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .assigneeIds(null)
                                .assigneeId(null)
                                .milestoneId(null)
                                .milestone(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .dueDate(null)
                                .startDate(null)
                                .confidential(null)
                                .discussionLocked(null)
                                .issueType(null)
                                .severity(null)
                                .weight(null)
                                .epicId(null)
                                .epicIid(null)
                                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))),
                Arguments.of(
                        "milestone id without milestone",
                        valid().milestoneId(3_000_000_000L).milestone(null)),
                Arguments.of(
                        "milestone without milestone id",
                        valid().milestoneId(null).milestone("item")),
                Arguments.of(
                        "epic id without epic iid",
                        valid().epicId(3_000_000_000L).epicIid(null)),
                Arguments.of("epic iid without epic id", valid().epicId(null).epicIid(3_000_000_000L)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectIssuesUpdatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
