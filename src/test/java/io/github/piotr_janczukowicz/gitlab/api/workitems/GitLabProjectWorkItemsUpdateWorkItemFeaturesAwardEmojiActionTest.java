package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiActionTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiAction> {

    GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiActionTest() {
        super(
                GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiAction.class,
                GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiAction::of,
                GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiAction::value,
                "unknown-value");
    }
}
