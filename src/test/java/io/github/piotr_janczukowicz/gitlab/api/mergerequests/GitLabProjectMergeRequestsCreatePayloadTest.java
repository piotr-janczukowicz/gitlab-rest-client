package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectMergeRequestsCreatePayloadTest {

    private static GitLabProjectMergeRequestsCreatePayloadBuilder valid() {
        return GitLabProjectMergeRequestsCreatePayloadBuilder.builder(
                MergeRequestsCatalogFixtures.projectMergeRequestsCreatePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("title", valid().title(null)),
                Arguments.of("sourceBranch", valid().sourceBranch(null)),
                Arguments.of("targetBranch", valid().targetBranch(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectMergeRequestsCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldCopyAssigneeIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectMergeRequestsCreatePayload value = GitLabProjectMergeRequestsCreatePayloadBuilder.builder(
                        MergeRequestsCatalogFixtures.projectMergeRequestsCreatePayload())
                .assigneeIds(source)
                .build();

        source.clear();

        assertThat(value.assigneeIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyReviewerIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectMergeRequestsCreatePayload value = GitLabProjectMergeRequestsCreatePayloadBuilder.builder(
                        MergeRequestsCatalogFixtures.projectMergeRequestsCreatePayload())
                .reviewerIds(source)
                .build();

        source.clear();

        assertThat(value.reviewerIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectMergeRequestsCreatePayload value = GitLabProjectMergeRequestsCreatePayloadBuilder.builder(
                        MergeRequestsCatalogFixtures.projectMergeRequestsCreatePayload())
                .labels(source)
                .build();

        source.clear();

        assertThat(value.labels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyAddLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectMergeRequestsCreatePayload value = GitLabProjectMergeRequestsCreatePayloadBuilder.builder(
                        MergeRequestsCatalogFixtures.projectMergeRequestsCreatePayload())
                .addLabels(source)
                .build();

        source.clear();

        assertThat(value.addLabels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyRemoveLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectMergeRequestsCreatePayload value = GitLabProjectMergeRequestsCreatePayloadBuilder.builder(
                        MergeRequestsCatalogFixtures.projectMergeRequestsCreatePayload())
                .removeLabels(source)
                .build();

        source.clear();

        assertThat(value.removeLabels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenMilestoneIsTooLong() {
        final GitLabProjectMergeRequestsCreatePayloadBuilder builder =
                GitLabProjectMergeRequestsCreatePayloadBuilder.builder(
                                MergeRequestsCatalogFixtures.projectMergeRequestsCreatePayload())
                        .milestoneId(null)
                        .milestone("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMilestoneHasTheMaximumLength() {
        final GitLabProjectMergeRequestsCreatePayloadBuilder builder =
                GitLabProjectMergeRequestsCreatePayloadBuilder.builder(
                                MergeRequestsCatalogFixtures.projectMergeRequestsCreatePayload())
                        .milestoneId(null)
                        .milestone("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMilestoneIdWithMilestone() {
        final GitLabProjectMergeRequestsCreatePayloadBuilder builder =
                GitLabProjectMergeRequestsCreatePayloadBuilder.builder(
                                MergeRequestsCatalogFixtures.projectMergeRequestsCreatePayload())
                        .milestoneId(3_000_000_000L)
                        .milestone("item");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("milestoneId and milestone must not both be given");
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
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
            final String name, final GitLabProjectMergeRequestsCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
