package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssigneesTest {

    @Test
    void constructor_shouldRefuseNull_whenAssigneeIdsIsNull() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssigneesBuilder builder =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssigneesBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesAssignees())
                        .assigneeIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("assigneeIds");
    }

    @Test
    void constructor_shouldRefuse_whenAssigneeIdsHasTooManyItems() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssigneesBuilder builder =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssigneesBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesAssignees())
                        .assigneeIds(List.of(
                                1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L, 10L, 11L, 12L, 13L, 14L, 15L, 16L, 17L, 18L, 19L,
                                20L, 21L, 22L, 23L, 24L, 25L, 26L, 27L, 28L, 29L, 30L, 31L));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyAssigneeIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssignees value =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssigneesBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesAssignees())
                        .assigneeIds(source)
                        .build();

        source.clear();

        assertThat(value.assigneeIds()).isEqualTo(List.of(1L));
    }
}
