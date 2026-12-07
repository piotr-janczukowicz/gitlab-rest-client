package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosActionTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction> {

    GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosActionTest() {
        super(
                GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction.class,
                GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction::of,
                GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction::value,
                "unknown-value");
    }
}
