package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsInTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsIn> {

    GitLabGroupWorkItemsListWorkItemsInTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsIn.class,
                GitLabGroupWorkItemsListWorkItemsIn::of,
                GitLabGroupWorkItemsListWorkItemsIn::value,
                "unknown-value");
    }
}
