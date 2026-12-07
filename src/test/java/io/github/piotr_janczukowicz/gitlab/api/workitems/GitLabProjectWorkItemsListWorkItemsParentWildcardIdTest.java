package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsParentWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsParentWildcardId> {

    GitLabProjectWorkItemsListWorkItemsParentWildcardIdTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsParentWildcardId.class,
                GitLabProjectWorkItemsListWorkItemsParentWildcardId::of,
                GitLabProjectWorkItemsListWorkItemsParentWildcardId::value,
                "unknown-value");
    }
}
