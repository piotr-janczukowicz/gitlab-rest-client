package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsParentWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsParentWildcardId> {

    GitLabGroupWorkItemsListWorkItemsParentWildcardIdTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsParentWildcardId.class,
                GitLabGroupWorkItemsListWorkItemsParentWildcardId::of,
                GitLabGroupWorkItemsListWorkItemsParentWildcardId::value,
                "unknown-value");
    }
}
