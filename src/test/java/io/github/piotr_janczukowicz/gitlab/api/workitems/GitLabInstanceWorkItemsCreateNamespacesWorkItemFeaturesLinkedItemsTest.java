package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsTest {

    @Test
    void constructor_shouldRefuseNull_whenWorkItemsIdsIsNull() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsBuilder builder =
                GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItems())
                        .workItemsIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("workItemsIds");
    }

    @Test
    void constructor_shouldRefuse_whenWorkItemsIdsHasTooManyItems() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsBuilder builder =
                GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItems())
                        .workItemsIds(List.of(
                                1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L, 10L, 11L, 12L, 13L, 14L, 15L, 16L, 17L, 18L, 19L,
                                20L, 21L, 22L, 23L, 24L, 25L, 26L, 27L, 28L, 29L, 30L, 31L));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyWorkItemsIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItems value =
                GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItems())
                        .workItemsIds(source)
                        .build();

        source.clear();

        assertThat(value.workItemsIds()).isEqualTo(List.of(1L));
    }
}
