package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiTest {

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder builder =
                GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesAwardEmoji())
                        .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder builder =
                GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesAwardEmoji())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
