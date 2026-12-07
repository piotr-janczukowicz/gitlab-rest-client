package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanTest {

    @Test
    void constructor_shouldRefuse_whenContentIsTooLong() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder builder =
                GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesAgentPlan())
                        .content("x".repeat(131_073));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContentHasTheMaximumLength() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder builder =
                GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesAgentPlan())
                        .content("x".repeat(131_072));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenReadinessScoreFeedbackIsTooLong() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder builder =
                GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesAgentPlan())
                        .readinessScoreFeedback("x".repeat(131_073));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenReadinessScoreFeedbackHasTheMaximumLength() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder builder =
                GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesAgentPlan())
                        .readinessScoreFeedback("x".repeat(131_072));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
