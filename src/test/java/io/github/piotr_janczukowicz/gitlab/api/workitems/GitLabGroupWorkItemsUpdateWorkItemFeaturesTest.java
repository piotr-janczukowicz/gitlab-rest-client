package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupWorkItemsUpdateWorkItemFeaturesTest {

    @Test
    void constructor_shouldRefuse_whenCustomFieldsHasTooManyItems() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder builder =
                GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeatures())
                        .customFields(List.of(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveCustomFieldsNull_whenCustomFieldsIsNull() {
        final GitLabGroupWorkItemsUpdateWorkItemFeatures value =
                GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeatures())
                        .customFields(null)
                        .build();

        assertThat(value.customFields()).isNull();
    }

    @Test
    void constructor_shouldCopyCustomFields_whenSourceChanges() {
        final List<GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomField> source =
                new ArrayList<>(List.of(WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField()));
        final GitLabGroupWorkItemsUpdateWorkItemFeatures value =
                GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeatures())
                        .customFields(source)
                        .build();

        source.clear();

        assertThat(value.customFields())
                .isEqualTo(List.of(WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField()));
    }
}
