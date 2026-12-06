package io.github.piotr_janczukowicz.gitlab.api.releases;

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
class GitLabProjectReleasesUpdatePayloadTest {

    @Test
    void constructor_shouldCopyMilestones_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectReleasesUpdatePayload value = GitLabProjectReleasesUpdatePayloadBuilder.builder(
                        ReleasesCatalogFixtures.projectReleasesUpdatePayload())
                .milestoneIds(null)
                .milestones(source)
                .build();

        source.clear();

        assertThat(value.milestones()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenMilestonesWithMilestoneIds() {
        final GitLabProjectReleasesUpdatePayloadBuilder builder = GitLabProjectReleasesUpdatePayloadBuilder.builder(
                        ReleasesCatalogFixtures.projectReleasesUpdatePayload())
                .milestones(List.of("item-0"))
                .milestoneIds(GitLabProjectReleasesUpdateMilestoneIds.of("text"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("milestones and milestoneIds must not both be given");
    }

    private static GitLabProjectReleasesUpdatePayloadBuilder valid() {
        return GitLabProjectReleasesUpdatePayloadBuilder.builder(
                ReleasesCatalogFixtures.projectReleasesUpdatePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "milestones without milestone ids",
                        valid().milestones(List.of("item-0")).milestoneIds(null)),
                Arguments.of(
                        "milestone ids without milestones",
                        valid().milestones(null).milestoneIds(GitLabProjectReleasesUpdateMilestoneIds.of("text"))));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectReleasesUpdatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
