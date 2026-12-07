package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsIterationWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsIterationWildcardId> {

    GitLabProjectWorkItemsListWorkItemsIterationWildcardIdTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsIterationWildcardId.class,
                GitLabProjectWorkItemsListWorkItemsIterationWildcardId::of,
                GitLabProjectWorkItemsListWorkItemsIterationWildcardId::value,
                "unknown-value");
    }
}
