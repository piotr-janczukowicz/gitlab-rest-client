package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsSubscribedTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsSubscribed> {

    GitLabProjectWorkItemsListWorkItemsSubscribedTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsSubscribed.class,
                GitLabProjectWorkItemsListWorkItemsSubscribed::of,
                GitLabProjectWorkItemsListWorkItemsSubscribed::value,
                "unknown-value");
    }
}
