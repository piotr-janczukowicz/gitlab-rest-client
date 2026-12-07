package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiTest {

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiBuilder builder =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmoji())
                        .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiBuilder builder =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmoji())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
