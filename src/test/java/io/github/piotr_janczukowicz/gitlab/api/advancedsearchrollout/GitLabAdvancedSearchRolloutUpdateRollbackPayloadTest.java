package io.github.piotr_janczukowicz.gitlab.api.advancedsearchrollout;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAdvancedSearchRolloutUpdateRollbackPayloadTest {

    @Test
    void constructor_shouldRefuse_whenPercentageIsBelowTheMinimum() {
        final GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder builder =
                GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder.builder(
                                AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRollbackPayload())
                        .percentage(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPercentageIsTheMinimum() {
        final GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder builder =
                GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder.builder(
                                AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRollbackPayload())
                        .percentage(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPercentageIsAboveTheMaximum() {
        final GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder builder =
                GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder.builder(
                                AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRollbackPayload())
                        .percentage(101);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPercentageIsTheMaximum() {
        final GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder builder =
                GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder.builder(
                                AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRollbackPayload())
                        .percentage(100);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenPlanIsNull() {
        final GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder builder =
                GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder.builder(
                                AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRollbackPayload())
                        .plan(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("plan");
    }
}
