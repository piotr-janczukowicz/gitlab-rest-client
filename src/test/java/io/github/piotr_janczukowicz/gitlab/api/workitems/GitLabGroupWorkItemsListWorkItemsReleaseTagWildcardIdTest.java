package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsReleaseTagWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsReleaseTagWildcardId> {

    GitLabGroupWorkItemsListWorkItemsReleaseTagWildcardIdTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsReleaseTagWildcardId.class,
                GitLabGroupWorkItemsListWorkItemsReleaseTagWildcardId::of,
                GitLabGroupWorkItemsListWorkItemsReleaseTagWildcardId::value,
                "unknown-value");
    }
}
