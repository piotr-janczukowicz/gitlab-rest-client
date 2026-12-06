package io.github.piotr_janczukowicz.gitlab.api.issues;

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
class GitLabProjectIssuesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitLabProjectIssuesCreatePayloadBuilder builder = GitLabProjectIssuesCreatePayloadBuilder.builder(
                        IssuesCatalogFixtures.projectIssuesCreatePayload())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void constructor_shouldCopyAssigneeIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectIssuesCreatePayload value = GitLabProjectIssuesCreatePayloadBuilder.builder(
                        IssuesCatalogFixtures.projectIssuesCreatePayload())
                .assigneeIds(source)
                .build();

        source.clear();

        assertThat(value.assigneeIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldRefuse_whenMilestoneIsTooLong() {
        final GitLabProjectIssuesCreatePayloadBuilder builder = GitLabProjectIssuesCreatePayloadBuilder.builder(
                        IssuesCatalogFixtures.projectIssuesCreatePayload())
                .milestoneId(null)
                .milestone("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMilestoneHasTheMaximumLength() {
        final GitLabProjectIssuesCreatePayloadBuilder builder = GitLabProjectIssuesCreatePayloadBuilder.builder(
                        IssuesCatalogFixtures.projectIssuesCreatePayload())
                .milestoneId(null)
                .milestone("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectIssuesCreatePayload value = GitLabProjectIssuesCreatePayloadBuilder.builder(
                        IssuesCatalogFixtures.projectIssuesCreatePayload())
                .labels(source)
                .build();

        source.clear();

        assertThat(value.labels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyAddLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectIssuesCreatePayload value = GitLabProjectIssuesCreatePayloadBuilder.builder(
                        IssuesCatalogFixtures.projectIssuesCreatePayload())
                .addLabels(source)
                .build();

        source.clear();

        assertThat(value.addLabels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyRemoveLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectIssuesCreatePayload value = GitLabProjectIssuesCreatePayloadBuilder.builder(
                        IssuesCatalogFixtures.projectIssuesCreatePayload())
                .removeLabels(source)
                .build();

        source.clear();

        assertThat(value.removeLabels()).isEqualTo(List.of("item-0"));
    }

    private static GitLabProjectIssuesCreatePayloadBuilder valid() {
        return GitLabProjectIssuesCreatePayloadBuilder.builder(IssuesCatalogFixtures.projectIssuesCreatePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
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
            final String name, final GitLabProjectIssuesCreatePayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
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
            final String name, final GitLabProjectIssuesCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
