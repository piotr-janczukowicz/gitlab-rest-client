package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiActionTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiAction> {

    GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiActionTest() {
        super(
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiAction.class,
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiAction::of,
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiAction::value,
                "unknown-value");
    }
}
