package io.github.piotr_janczukowicz.gitlab.api.freezeperiods;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class FreezePeriodsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenFreezePeriodIsCopied() {
        final GitLabFreezePeriod fixture = FreezePeriodsCatalogFixtures.freezePeriod();

        assertThat(GitLabFreezePeriodBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFreezePeriodsCreatePayloadIsCopied() {
        final GitLabProjectFreezePeriodsCreatePayload fixture =
                FreezePeriodsCatalogFixtures.projectFreezePeriodsCreatePayload();

        assertThat(GitLabProjectFreezePeriodsCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFreezePeriodsUpdatePayloadIsCopied() {
        final GitLabProjectFreezePeriodsUpdatePayload fixture =
                FreezePeriodsCatalogFixtures.projectFreezePeriodsUpdatePayload();

        assertThat(GitLabProjectFreezePeriodsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
