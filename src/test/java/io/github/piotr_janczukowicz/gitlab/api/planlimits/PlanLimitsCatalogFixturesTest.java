package io.github.piotr_janczukowicz.gitlab.api.planlimits;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PlanLimitsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenPlanLimitIsCopied() {
        final GitLabPlanLimit fixture = PlanLimitsCatalogFixtures.planLimit();

        assertThat(GitLabPlanLimitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPlanLimitsGetFilterIsCopied() {
        final GitLabPlanLimitsGetFilter fixture = PlanLimitsCatalogFixtures.planLimitsGetFilter();

        assertThat(GitLabPlanLimitsGetFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPlanLimitsUpdatePayloadIsCopied() {
        final GitLabPlanLimitsUpdatePayload fixture = PlanLimitsCatalogFixtures.planLimitsUpdatePayload();

        assertThat(GitLabPlanLimitsUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
