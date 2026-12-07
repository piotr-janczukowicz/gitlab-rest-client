package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsWeightWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsWeightWildcardId> {

    GitLabProjectWorkItemsListWorkItemsWeightWildcardIdTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsWeightWildcardId.class,
                GitLabProjectWorkItemsListWorkItemsWeightWildcardId::of,
                GitLabProjectWorkItemsListWorkItemsWeightWildcardId::value,
                "unknown-value");
    }
}
