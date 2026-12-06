package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectFeatureFlagsCreateStrategyScopeTest {

    @Test
    void constructor_shouldRefuseNull_whenEnvironmentScopeIsNull() {
        final GitLabProjectFeatureFlagsCreateStrategyScopeBuilder builder =
                GitLabProjectFeatureFlagsCreateStrategyScopeBuilder.builder(
                                FeatureFlagsCatalogFixtures.projectFeatureFlagsCreateStrategyScope())
                        .environmentScope(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("environmentScope");
    }
}
