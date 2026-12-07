package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectWorkItemsCreateWorkItemFeaturesTest {

    @Test
    void constructor_shouldCopyCustomFields_whenSourceChanges() {
        final List<GitLabProjectWorkItemsCreateWorkItemFeaturesCustomField> source =
                new ArrayList<>(List.of(WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesCustomField()));
        final GitLabProjectWorkItemsCreateWorkItemFeatures value =
                GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeatures())
                        .customFields(source)
                        .build();

        source.clear();

        assertThat(value.customFields())
                .isEqualTo(List.of(WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesCustomField()));
    }
}
