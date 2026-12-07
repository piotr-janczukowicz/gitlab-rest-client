package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosActionTest
        extends AbstractClosedStringEnumTest<
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosAction> {

    GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosActionTest() {
        super(
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosAction.class,
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosAction::of,
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosAction::value,
                "unknown-value");
    }
}
