package io.github.piotr_janczukowicz.gitlab.api.advancedsearchrollout;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAdvancedSearchRolloutUpdateRolloutPayloadTest {

    @Test
    void constructor_shouldRefuse_whenPercentageIsBelowTheMinimum() {
        final GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder builder =
                GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder.builder(
                                AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRolloutPayload())
                        .percentage(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPercentageIsTheMinimum() {
        final GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder builder =
                GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder.builder(
                                AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRolloutPayload())
                        .percentage(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPercentageIsAboveTheMaximum() {
        final GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder builder =
                GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder.builder(
                                AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRolloutPayload())
                        .percentage(101);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPercentageIsTheMaximum() {
        final GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder builder =
                GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder.builder(
                                AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRolloutPayload())
                        .percentage(100);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenPlanIsNull() {
        final GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder builder =
                GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder.builder(
                                AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRolloutPayload())
                        .plan(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("plan");
    }
}
