package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsSubscribedTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsSubscribed> {

    GitLabGroupWorkItemsListWorkItemsSubscribedTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsSubscribed.class,
                GitLabGroupWorkItemsListWorkItemsSubscribed::of,
                GitLabGroupWorkItemsListWorkItemsSubscribed::value,
                "unknown-value");
    }
}
