package io.github.piotr_janczukowicz.gitlab.api.groupmilestones;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupMilestonesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupMilestonesCreatePayloadIsCopied() {
        final GitLabGroupMilestonesCreatePayload fixture =
                GroupMilestonesCatalogFixtures.groupMilestonesCreatePayload();

        assertThat(GitLabGroupMilestonesCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMilestonesListFilterIsCopied() {
        final GitLabGroupMilestonesListFilter fixture = GroupMilestonesCatalogFixtures.groupMilestonesListFilter();

        assertThat(GitLabGroupMilestonesListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMilestonesUpdatePayloadIsCopied() {
        final GitLabGroupMilestonesUpdatePayload fixture =
                GroupMilestonesCatalogFixtures.groupMilestonesUpdatePayload();

        assertThat(GitLabGroupMilestonesUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
