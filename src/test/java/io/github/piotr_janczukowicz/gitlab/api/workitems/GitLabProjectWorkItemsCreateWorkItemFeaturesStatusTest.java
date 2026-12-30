package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectWorkItemsCreateWorkItemFeaturesStatusTest {

    @Test
    void constructor_shouldRefuse_whenNameIsTooShort() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesStatusBuilder builder =
                GitLabProjectWorkItemsCreateWorkItemFeaturesStatusBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesStatus())
                        .name("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMinimumLength() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesStatusBuilder builder =
                GitLabProjectWorkItemsCreateWorkItemFeaturesStatusBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesStatus())
                        .name("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
