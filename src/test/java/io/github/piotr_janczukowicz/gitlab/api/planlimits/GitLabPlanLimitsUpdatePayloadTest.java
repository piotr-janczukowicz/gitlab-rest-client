package io.github.piotr_janczukowicz.gitlab.api.planlimits;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPlanLimitsUpdatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPlanNameIsNull() {
        final GitLabPlanLimitsUpdatePayloadBuilder builder = GitLabPlanLimitsUpdatePayloadBuilder.builder(
                        PlanLimitsCatalogFixtures.planLimitsUpdatePayload())
                .planName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("planName");
    }

    @Test
    void constructor_shouldRefuse_whenCiPipelineInputsCountIsBelowTheMinimum() {
        final GitLabPlanLimitsUpdatePayloadBuilder builder = GitLabPlanLimitsUpdatePayloadBuilder.builder(
                        PlanLimitsCatalogFixtures.planLimitsUpdatePayload())
                .ciPipelineInputsCount(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCiPipelineInputsCountIsTheMinimum() {
        final GitLabPlanLimitsUpdatePayloadBuilder builder = GitLabPlanLimitsUpdatePayloadBuilder.builder(
                        PlanLimitsCatalogFixtures.planLimitsUpdatePayload())
                .ciPipelineInputsCount(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenCiPipelineInputsCountIsAboveTheMaximum() {
        final GitLabPlanLimitsUpdatePayloadBuilder builder = GitLabPlanLimitsUpdatePayloadBuilder.builder(
                        PlanLimitsCatalogFixtures.planLimitsUpdatePayload())
                .ciPipelineInputsCount(501);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCiPipelineInputsCountIsTheMaximum() {
        final GitLabPlanLimitsUpdatePayloadBuilder builder = GitLabPlanLimitsUpdatePayloadBuilder.builder(
                        PlanLimitsCatalogFixtures.planLimitsUpdatePayload())
                .ciPipelineInputsCount(500);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
