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
}
