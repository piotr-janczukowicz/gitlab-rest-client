package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectWorkItemsCreateWorkItemFeaturesDescriptionTest {

    @Test
    void constructor_shouldRefuseNull_whenDescriptionIsNull() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesDescriptionBuilder builder =
                GitLabProjectWorkItemsCreateWorkItemFeaturesDescriptionBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesDescription())
                        .description(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("description");
    }
}
