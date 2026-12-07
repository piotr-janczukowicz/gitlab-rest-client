package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsSubscribedTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsSubscribed> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsSubscribedTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsSubscribed.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsSubscribed::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsSubscribed::value,
                "unknown-value");
    }
}
