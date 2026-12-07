package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupWorkItemsCreateWorkItemFeaturesCustomFieldTest {

    @Test
    void constructor_shouldCopySelectedOptionIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabGroupWorkItemsCreateWorkItemFeaturesCustomField value =
                GitLabGroupWorkItemsCreateWorkItemFeaturesCustomFieldBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesCustomField())
                        .selectedOptionIds(source)
                        .build();

        source.clear();

        assertThat(value.selectedOptionIds()).isEqualTo(List.of(1L));
    }
}
