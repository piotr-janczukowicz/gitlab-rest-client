package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsInTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsIn> {

    GitLabProjectWorkItemsListWorkItemsInTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsIn.class,
                GitLabProjectWorkItemsListWorkItemsIn::of,
                GitLabProjectWorkItemsListWorkItemsIn::value,
                "unknown-value");
    }
}
