package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsNotIterationWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsNotIterationWildcardId> {

    GitLabGroupWorkItemsListWorkItemsNotIterationWildcardIdTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsNotIterationWildcardId.class,
                GitLabGroupWorkItemsListWorkItemsNotIterationWildcardId::of,
                GitLabGroupWorkItemsListWorkItemsNotIterationWildcardId::value,
                "unknown-value");
    }
}
