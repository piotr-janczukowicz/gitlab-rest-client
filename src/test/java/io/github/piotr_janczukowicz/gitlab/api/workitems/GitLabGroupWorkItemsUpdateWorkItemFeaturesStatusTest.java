package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupWorkItemsUpdateWorkItemFeaturesStatusTest {

    @Test
    void constructor_shouldRefuse_whenNameIsTooShort() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesStatusBuilder builder =
                GitLabGroupWorkItemsUpdateWorkItemFeaturesStatusBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesStatus())
                        .name("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMinimumLength() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesStatusBuilder builder =
                GitLabGroupWorkItemsUpdateWorkItemFeaturesStatusBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesStatus())
                        .name("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
