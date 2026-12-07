package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsTest {

    @Test
    void constructor_shouldRefuseNull_whenContactIdsIsNull() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsBuilder builder =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContacts())
                        .contactIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("contactIds");
    }

    @Test
    void constructor_shouldCopyContactIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContacts value =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContacts())
                        .contactIds(source)
                        .build();

        source.clear();

        assertThat(value.contactIds()).isEqualTo(List.of(1L));
    }
}
