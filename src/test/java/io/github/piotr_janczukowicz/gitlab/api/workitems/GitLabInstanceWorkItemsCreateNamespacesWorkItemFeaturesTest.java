package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesTest {

    @Test
    void constructor_shouldCopyCustomFields_whenSourceChanges() {
        final List<GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomField> source = new ArrayList<>(
                List.of(WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesCustomField()));
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeatures value =
                GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeatures())
                        .customFields(source)
                        .build();

        source.clear();

        assertThat(value.customFields())
                .isEqualTo(List.of(
                        WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesCustomField()));
    }
}
