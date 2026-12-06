package io.github.piotr_janczukowicz.gitlab.api.freezeperiods;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectFreezePeriodsCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenFreezeStartIsNull() {
        final GitLabProjectFreezePeriodsCreatePayloadBuilder builder =
                GitLabProjectFreezePeriodsCreatePayloadBuilder.builder(
                                FreezePeriodsCatalogFixtures.projectFreezePeriodsCreatePayload())
                        .freezeStart(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("freezeStart");
    }

    @Test
    void constructor_shouldRefuseNull_whenFreezeEndIsNull() {
        final GitLabProjectFreezePeriodsCreatePayloadBuilder builder =
                GitLabProjectFreezePeriodsCreatePayloadBuilder.builder(
                                FreezePeriodsCatalogFixtures.projectFreezePeriodsCreatePayload())
                        .freezeEnd(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("freezeEnd");
    }
}
