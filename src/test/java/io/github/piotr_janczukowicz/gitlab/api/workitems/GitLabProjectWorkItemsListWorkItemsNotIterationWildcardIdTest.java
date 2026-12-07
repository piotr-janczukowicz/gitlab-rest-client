package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsNotIterationWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsNotIterationWildcardId> {

    GitLabProjectWorkItemsListWorkItemsNotIterationWildcardIdTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsNotIterationWildcardId.class,
                GitLabProjectWorkItemsListWorkItemsNotIterationWildcardId::of,
                GitLabProjectWorkItemsListWorkItemsNotIterationWildcardId::value,
                "unknown-value");
    }
}
