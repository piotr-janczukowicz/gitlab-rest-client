package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosActionTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction> {

    GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosActionTest() {
        super(
                GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction.class,
                GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction::of,
                GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction::value,
                "unknown-value");
    }
}
