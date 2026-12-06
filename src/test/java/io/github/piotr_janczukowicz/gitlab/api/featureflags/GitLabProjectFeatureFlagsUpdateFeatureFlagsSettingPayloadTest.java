package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenMinimumRoleIsNull() {
        final GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingPayloadBuilder builder =
                GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingPayloadBuilder.builder(
                                FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdateFeatureFlagsSettingPayload())
                        .minimumRole(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("minimumRole");
    }
}
