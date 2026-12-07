package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectMergeRequestsUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenTitleIsTooShort() {
        final GitLabProjectMergeRequestsUpdatePayloadBuilder builder =
                GitLabProjectMergeRequestsUpdatePayloadBuilder.builder(
                                MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload())
                        .targetBranch(null)
                        .stateEvent(null)
                        .discussionLocked(null)
                        .assigneeId(null)
                        .assigneeIds(null)
                        .reviewerIds(null)
                        .description(null)
                        .labels(null)
                        .addLabels(null)
                        .removeLabels(null)
                        .milestoneId(null)
                        .milestone(null)
                        .removeSourceBranch(null)
                        .allowCollaboration(null)
                        .allowMaintainerToPush(null)
                        .squash(null)
                        .mergeAfter(null)
                        .title("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTitleHasTheMinimumLength() {
        final GitLabProjectMergeRequestsUpdatePayloadBuilder builder =
                GitLabProjectMergeRequestsUpdatePayloadBuilder.builder(
                                MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload())
                        .targetBranch(null)
                        .stateEvent(null)
                        .discussionLocked(null)
                        .assigneeId(null)
                        .assigneeIds(null)
                        .reviewerIds(null)
                        .description(null)
                        .labels(null)
                        .addLabels(null)
                        .removeLabels(null)
                        .milestoneId(null)
                        .milestone(null)
                        .removeSourceBranch(null)
                        .allowCollaboration(null)
                        .allowMaintainerToPush(null)
                        .squash(null)
                        .mergeAfter(null)
                        .title("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTargetBranchIsTooShort() {
        final GitLabProjectMergeRequestsUpdatePayloadBuilder builder =
                GitLabProjectMergeRequestsUpdatePayloadBuilder.builder(
                                MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload())
                        .title(null)
                        .stateEvent(null)
                        .discussionLocked(null)
                        .assigneeId(null)
                        .assigneeIds(null)
                        .reviewerIds(null)
                        .description(null)
                        .labels(null)
                        .addLabels(null)
                        .removeLabels(null)
                        .milestoneId(null)
                        .milestone(null)
                        .removeSourceBranch(null)
                        .allowCollaboration(null)
                        .allowMaintainerToPush(null)
                        .squash(null)
                        .mergeAfter(null)
                        .targetBranch("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTargetBranchHasTheMinimumLength() {
        final GitLabProjectMergeRequestsUpdatePayloadBuilder builder =
                GitLabProjectMergeRequestsUpdatePayloadBuilder.builder(
                                MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload())
                        .title(null)
                        .stateEvent(null)
                        .discussionLocked(null)
                        .assigneeId(null)
                        .assigneeIds(null)
                        .reviewerIds(null)
                        .description(null)
                        .labels(null)
                        .addLabels(null)
                        .removeLabels(null)
                        .milestoneId(null)
                        .milestone(null)
                        .removeSourceBranch(null)
                        .allowCollaboration(null)
                        .allowMaintainerToPush(null)
                        .squash(null)
                        .mergeAfter(null)
                        .targetBranch("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenLockVersionIsBelowTheMinimum() {
        final GitLabProjectMergeRequestsUpdatePayloadBuilder builder =
                GitLabProjectMergeRequestsUpdatePayloadBuilder.builder(
                                MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload())
                        .lockVersion(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLockVersionIsTheMinimum() {
        final GitLabProjectMergeRequestsUpdatePayloadBuilder builder =
                GitLabProjectMergeRequestsUpdatePayloadBuilder.builder(
                                MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload())
                        .lockVersion(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldAccept_whenLockVersionIsTheMaximum() {
        final GitLabProjectMergeRequestsUpdatePayloadBuilder builder =
                GitLabProjectMergeRequestsUpdatePayloadBuilder.builder(
                                MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload())
                        .lockVersion(2_147_483_647);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyAssigneeIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectMergeRequestsUpdatePayload value = GitLabProjectMergeRequestsUpdatePayloadBuilder.builder(
                        MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload())
                .title(null)
                .targetBranch(null)
                .stateEvent(null)
                .discussionLocked(null)
                .assigneeId(null)
                .reviewerIds(null)
                .description(null)
                .labels(null)
                .addLabels(null)
                .removeLabels(null)
                .milestoneId(null)
                .milestone(null)
                .removeSourceBranch(null)
                .allowCollaboration(null)
                .allowMaintainerToPush(null)
                .squash(null)
                .mergeAfter(null)
                .assigneeIds(source)
                .build();

        source.clear();

        assertThat(value.assigneeIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyReviewerIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectMergeRequestsUpdatePayload value = GitLabProjectMergeRequestsUpdatePayloadBuilder.builder(
                        MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload())
                .title(null)
                .targetBranch(null)
                .stateEvent(null)
                .discussionLocked(null)
                .assigneeId(null)
                .assigneeIds(null)
                .description(null)
                .labels(null)
                .addLabels(null)
                .removeLabels(null)
                .milestoneId(null)
                .milestone(null)
                .removeSourceBranch(null)
                .allowCollaboration(null)
                .allowMaintainerToPush(null)
                .squash(null)
                .mergeAfter(null)
                .reviewerIds(source)
                .build();

        source.clear();

        assertThat(value.reviewerIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectMergeRequestsUpdatePayload value = GitLabProjectMergeRequestsUpdatePayloadBuilder.builder(
                        MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload())
                .title(null)
                .targetBranch(null)
                .stateEvent(null)
                .discussionLocked(null)
                .assigneeId(null)
                .assigneeIds(null)
                .reviewerIds(null)
                .description(null)
                .addLabels(null)
                .removeLabels(null)
                .milestoneId(null)
                .milestone(null)
                .removeSourceBranch(null)
                .allowCollaboration(null)
                .allowMaintainerToPush(null)
                .squash(null)
                .mergeAfter(null)
                .labels(source)
                .build();

        source.clear();

        assertThat(value.labels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyAddLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectMergeRequestsUpdatePayload value = GitLabProjectMergeRequestsUpdatePayloadBuilder.builder(
                        MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload())
                .title(null)
                .targetBranch(null)
                .stateEvent(null)
                .discussionLocked(null)
                .assigneeId(null)
                .assigneeIds(null)
                .reviewerIds(null)
                .description(null)
                .labels(null)
                .removeLabels(null)
                .milestoneId(null)
                .milestone(null)
                .removeSourceBranch(null)
                .allowCollaboration(null)
                .allowMaintainerToPush(null)
                .squash(null)
                .mergeAfter(null)
                .addLabels(source)
                .build();

        source.clear();

        assertThat(value.addLabels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyRemoveLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectMergeRequestsUpdatePayload value = GitLabProjectMergeRequestsUpdatePayloadBuilder.builder(
                        MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload())
                .title(null)
                .targetBranch(null)
                .stateEvent(null)
                .discussionLocked(null)
                .assigneeId(null)
                .assigneeIds(null)
                .reviewerIds(null)
                .description(null)
                .labels(null)
                .addLabels(null)
                .milestoneId(null)
                .milestone(null)
                .removeSourceBranch(null)
                .allowCollaboration(null)
                .allowMaintainerToPush(null)
                .squash(null)
                .mergeAfter(null)
                .removeLabels(source)
                .build();

        source.clear();

        assertThat(value.removeLabels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenMilestoneIsTooLong() {
        final GitLabProjectMergeRequestsUpdatePayloadBuilder builder =
                GitLabProjectMergeRequestsUpdatePayloadBuilder.builder(
                                MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload())
                        .title(null)
                        .targetBranch(null)
                        .stateEvent(null)
                        .discussionLocked(null)
                        .assigneeId(null)
                        .assigneeIds(null)
                        .reviewerIds(null)
                        .description(null)
                        .labels(null)
                        .addLabels(null)
                        .removeLabels(null)
                        .milestoneId(null)
                        .removeSourceBranch(null)
                        .allowCollaboration(null)
                        .allowMaintainerToPush(null)
                        .squash(null)
                        .mergeAfter(null)
                        .milestoneId(null)
                        .milestone("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMilestoneHasTheMaximumLength() {
        final GitLabProjectMergeRequestsUpdatePayloadBuilder builder =
                GitLabProjectMergeRequestsUpdatePayloadBuilder.builder(
                                MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload())
                        .title(null)
                        .targetBranch(null)
                        .stateEvent(null)
                        .discussionLocked(null)
                        .assigneeId(null)
                        .assigneeIds(null)
                        .reviewerIds(null)
                        .description(null)
                        .labels(null)
                        .addLabels(null)
                        .removeLabels(null)
                        .milestoneId(null)
                        .removeSourceBranch(null)
                        .allowCollaboration(null)
                        .allowMaintainerToPush(null)
                        .squash(null)
                        .mergeAfter(null)
                        .milestoneId(null)
                        .milestone("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    private static GitLabProjectMergeRequestsUpdatePayloadBuilder valid() {
        return GitLabProjectMergeRequestsUpdatePayloadBuilder.builder(
                MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().title(null)
                                .targetBranch(null)
                                .stateEvent(null)
                                .discussionLocked(null)
                                .assigneeId(null)
                                .assigneeIds(null)
                                .reviewerIds(null)
                                .description(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .milestoneId(null)
                                .milestone(null)
                                .removeSourceBranch(null)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(null)
                                .squash(null)
                                .mergeAfter(null),
                        "at least one of title, targetBranch, stateEvent, discussionLocked, assigneeId, assigneeIds, reviewerIds, description, labels, addLabels, removeLabels, milestoneId, milestone, removeSourceBranch, allowCollaboration, allowMaintainerToPush, squash or mergeAfter is required"),
                Arguments.of(
                        "milestone id with milestone",
                        valid().milestoneId(3_000_000_000L).milestone("item"),
                        "milestoneId and milestone must not both be given"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabProjectMergeRequestsUpdatePayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only title is given",
                        valid().title("item")
                                .targetBranch(null)
                                .stateEvent(null)
                                .discussionLocked(null)
                                .assigneeId(null)
                                .assigneeIds(null)
                                .reviewerIds(null)
                                .description(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .milestoneId(null)
                                .milestone(null)
                                .removeSourceBranch(null)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(null)
                                .squash(null)
                                .mergeAfter(null)),
                Arguments.of(
                        "only target branch is given",
                        valid().title(null)
                                .targetBranch("item")
                                .stateEvent(null)
                                .discussionLocked(null)
                                .assigneeId(null)
                                .assigneeIds(null)
                                .reviewerIds(null)
                                .description(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .milestoneId(null)
                                .milestone(null)
                                .removeSourceBranch(null)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(null)
                                .squash(null)
                                .mergeAfter(null)),
                Arguments.of(
                        "only state event is given",
                        valid().title(null)
                                .targetBranch(null)
                                .stateEvent(GitLabProjectMergeRequestsUpdateStateEvent.CLOSE)
                                .discussionLocked(null)
                                .assigneeId(null)
                                .assigneeIds(null)
                                .reviewerIds(null)
                                .description(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .milestoneId(null)
                                .milestone(null)
                                .removeSourceBranch(null)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(null)
                                .squash(null)
                                .mergeAfter(null)),
                Arguments.of(
                        "only discussion locked is given",
                        valid().title(null)
                                .targetBranch(null)
                                .stateEvent(null)
                                .discussionLocked(true)
                                .assigneeId(null)
                                .assigneeIds(null)
                                .reviewerIds(null)
                                .description(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .milestoneId(null)
                                .milestone(null)
                                .removeSourceBranch(null)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(null)
                                .squash(null)
                                .mergeAfter(null)),
                Arguments.of(
                        "only assignee id is given",
                        valid().title(null)
                                .targetBranch(null)
                                .stateEvent(null)
                                .discussionLocked(null)
                                .assigneeId(3_000_000_000L)
                                .assigneeIds(null)
                                .reviewerIds(null)
                                .description(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .milestoneId(null)
                                .milestone(null)
                                .removeSourceBranch(null)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(null)
                                .squash(null)
                                .mergeAfter(null)),
                Arguments.of(
                        "only assignee ids is given",
                        valid().title(null)
                                .targetBranch(null)
                                .stateEvent(null)
                                .discussionLocked(null)
                                .assigneeId(null)
                                .assigneeIds(List.of(1L))
                                .reviewerIds(null)
                                .description(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .milestoneId(null)
                                .milestone(null)
                                .removeSourceBranch(null)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(null)
                                .squash(null)
                                .mergeAfter(null)),
                Arguments.of(
                        "only reviewer ids is given",
                        valid().title(null)
                                .targetBranch(null)
                                .stateEvent(null)
                                .discussionLocked(null)
                                .assigneeId(null)
                                .assigneeIds(null)
                                .reviewerIds(List.of(1L))
                                .description(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .milestoneId(null)
                                .milestone(null)
                                .removeSourceBranch(null)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(null)
                                .squash(null)
                                .mergeAfter(null)),
                Arguments.of(
                        "only description is given",
                        valid().title(null)
                                .targetBranch(null)
                                .stateEvent(null)
                                .discussionLocked(null)
                                .assigneeId(null)
                                .assigneeIds(null)
                                .reviewerIds(null)
                                .description("item")
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .milestoneId(null)
                                .milestone(null)
                                .removeSourceBranch(null)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(null)
                                .squash(null)
                                .mergeAfter(null)),
                Arguments.of(
                        "only labels is given",
                        valid().title(null)
                                .targetBranch(null)
                                .stateEvent(null)
                                .discussionLocked(null)
                                .assigneeId(null)
                                .assigneeIds(null)
                                .reviewerIds(null)
                                .description(null)
                                .labels(List.of("item-0"))
                                .addLabels(null)
                                .removeLabels(null)
                                .milestoneId(null)
                                .milestone(null)
                                .removeSourceBranch(null)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(null)
                                .squash(null)
                                .mergeAfter(null)),
                Arguments.of(
                        "only add labels is given",
                        valid().title(null)
                                .targetBranch(null)
                                .stateEvent(null)
                                .discussionLocked(null)
                                .assigneeId(null)
                                .assigneeIds(null)
                                .reviewerIds(null)
                                .description(null)
                                .labels(null)
                                .addLabels(List.of("item-0"))
                                .removeLabels(null)
                                .milestoneId(null)
                                .milestone(null)
                                .removeSourceBranch(null)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(null)
                                .squash(null)
                                .mergeAfter(null)),
                Arguments.of(
                        "only remove labels is given",
                        valid().title(null)
                                .targetBranch(null)
                                .stateEvent(null)
                                .discussionLocked(null)
                                .assigneeId(null)
                                .assigneeIds(null)
                                .reviewerIds(null)
                                .description(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(List.of("item-0"))
                                .milestoneId(null)
                                .milestone(null)
                                .removeSourceBranch(null)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(null)
                                .squash(null)
                                .mergeAfter(null)),
                Arguments.of(
                        "only milestone id is given",
                        valid().title(null)
                                .targetBranch(null)
                                .stateEvent(null)
                                .discussionLocked(null)
                                .assigneeId(null)
                                .assigneeIds(null)
                                .reviewerIds(null)
                                .description(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .milestoneId(3_000_000_000L)
                                .milestone(null)
                                .removeSourceBranch(null)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(null)
                                .squash(null)
                                .mergeAfter(null)),
                Arguments.of(
                        "only milestone is given",
                        valid().title(null)
                                .targetBranch(null)
                                .stateEvent(null)
                                .discussionLocked(null)
                                .assigneeId(null)
                                .assigneeIds(null)
                                .reviewerIds(null)
                                .description(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .milestoneId(null)
                                .milestone("item")
                                .removeSourceBranch(null)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(null)
                                .squash(null)
                                .mergeAfter(null)),
                Arguments.of(
                        "only remove source branch is given",
                        valid().title(null)
                                .targetBranch(null)
                                .stateEvent(null)
                                .discussionLocked(null)
                                .assigneeId(null)
                                .assigneeIds(null)
                                .reviewerIds(null)
                                .description(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .milestoneId(null)
                                .milestone(null)
                                .removeSourceBranch(true)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(null)
                                .squash(null)
                                .mergeAfter(null)),
                Arguments.of(
                        "only allow collaboration is given",
                        valid().title(null)
                                .targetBranch(null)
                                .stateEvent(null)
                                .discussionLocked(null)
                                .assigneeId(null)
                                .assigneeIds(null)
                                .reviewerIds(null)
                                .description(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .milestoneId(null)
                                .milestone(null)
                                .removeSourceBranch(null)
                                .allowCollaboration(true)
                                .allowMaintainerToPush(null)
                                .squash(null)
                                .mergeAfter(null)),
                Arguments.of(
                        "only allow maintainer to push is given",
                        valid().title(null)
                                .targetBranch(null)
                                .stateEvent(null)
                                .discussionLocked(null)
                                .assigneeId(null)
                                .assigneeIds(null)
                                .reviewerIds(null)
                                .description(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .milestoneId(null)
                                .milestone(null)
                                .removeSourceBranch(null)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(true)
                                .squash(null)
                                .mergeAfter(null)),
                Arguments.of(
                        "only squash is given",
                        valid().title(null)
                                .targetBranch(null)
                                .stateEvent(null)
                                .discussionLocked(null)
                                .assigneeId(null)
                                .assigneeIds(null)
                                .reviewerIds(null)
                                .description(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .milestoneId(null)
                                .milestone(null)
                                .removeSourceBranch(null)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(null)
                                .squash(true)
                                .mergeAfter(null)),
                Arguments.of(
                        "only merge after is given",
                        valid().title(null)
                                .targetBranch(null)
                                .stateEvent(null)
                                .discussionLocked(null)
                                .assigneeId(null)
                                .assigneeIds(null)
                                .reviewerIds(null)
                                .description(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .milestoneId(null)
                                .milestone(null)
                                .removeSourceBranch(null)
                                .allowCollaboration(null)
                                .allowMaintainerToPush(null)
                                .squash(null)
                                .mergeAfter(Instant.parse("2026-01-01T00:00:00Z"))),
                Arguments.of(
                        "milestone id without milestone",
                        valid().milestoneId(3_000_000_000L).milestone(null)),
                Arguments.of(
                        "milestone without milestone id",
                        valid().milestoneId(null).milestone("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectMergeRequestsUpdatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
