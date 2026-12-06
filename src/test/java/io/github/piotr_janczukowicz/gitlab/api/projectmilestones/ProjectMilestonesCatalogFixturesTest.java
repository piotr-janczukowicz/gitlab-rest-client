package io.github.piotr_janczukowicz.gitlab.api.projectmilestones;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectMilestonesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectMilestonesCreatePayloadIsCopied() {
        final GitLabProjectMilestonesCreatePayload fixture =
                ProjectMilestonesCatalogFixtures.projectMilestonesCreatePayload();

        assertThat(GitLabProjectMilestonesCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMilestonesListFilterIsCopied() {
        final GitLabProjectMilestonesListFilter fixture =
                ProjectMilestonesCatalogFixtures.projectMilestonesListFilter();

        assertThat(GitLabProjectMilestonesListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMilestonesUpdatePayloadIsCopied() {
        final GitLabProjectMilestonesUpdatePayload fixture =
                ProjectMilestonesCatalogFixtures.projectMilestonesUpdatePayload();

        assertThat(GitLabProjectMilestonesUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
