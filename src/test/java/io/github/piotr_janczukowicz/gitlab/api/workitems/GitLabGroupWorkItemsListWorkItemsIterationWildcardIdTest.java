package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsIterationWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsIterationWildcardId> {

    GitLabGroupWorkItemsListWorkItemsIterationWildcardIdTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsIterationWildcardId.class,
                GitLabGroupWorkItemsListWorkItemsIterationWildcardId::of,
                GitLabGroupWorkItemsListWorkItemsIterationWildcardId::value,
                "unknown-value");
    }
}
