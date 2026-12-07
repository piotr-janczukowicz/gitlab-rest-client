package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsWeightWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsWeightWildcardId> {

    GitLabGroupWorkItemsListWorkItemsWeightWildcardIdTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsWeightWildcardId.class,
                GitLabGroupWorkItemsListWorkItemsWeightWildcardId::of,
                GitLabGroupWorkItemsListWorkItemsWeightWildcardId::value,
                "unknown-value");
    }
}
