package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectWorkItemsUpdateWorkItemFeaturesTest {

    @Test
    void constructor_shouldRefuse_whenCustomFieldsHasTooManyItems() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder builder =
                GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeatures())
                        .customFields(List.of(
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField(),
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveCustomFieldsNull_whenCustomFieldsIsNull() {
        final GitLabProjectWorkItemsUpdateWorkItemFeatures value =
                GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeatures())
                        .customFields(null)
                        .build();

        assertThat(value.customFields()).isNull();
    }

    @Test
    void constructor_shouldCopyCustomFields_whenSourceChanges() {
        final List<GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomField> source =
                new ArrayList<>(List.of(WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField()));
        final GitLabProjectWorkItemsUpdateWorkItemFeatures value =
                GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeatures())
                        .customFields(source)
                        .build();

        source.clear();

        assertThat(value.customFields())
                .isEqualTo(List.of(WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField()));
    }
}
