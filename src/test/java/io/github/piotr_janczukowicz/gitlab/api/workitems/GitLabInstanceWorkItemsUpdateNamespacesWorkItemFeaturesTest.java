package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTest {

    @Test
    void constructor_shouldRefuse_whenCustomFieldsHasTooManyItems() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder builder =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeatures())
                        .customFields(List.of(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures
                                        .instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveCustomFieldsNull_whenCustomFieldsIsNull() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeatures value =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeatures())
                        .customFields(null)
                        .build();

        assertThat(value.customFields()).isNull();
    }

    @Test
    void constructor_shouldCopyCustomFields_whenSourceChanges() {
        final List<GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField> source = new ArrayList<>(
                List.of(WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField()));
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeatures value =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeatures())
                        .customFields(source)
                        .build();

        source.clear();

        assertThat(value.customFields())
                .isEqualTo(List.of(
                        WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField()));
    }
}
