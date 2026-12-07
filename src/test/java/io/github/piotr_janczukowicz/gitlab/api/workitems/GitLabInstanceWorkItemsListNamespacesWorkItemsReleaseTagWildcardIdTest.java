package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsReleaseTagWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsReleaseTagWildcardId> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsReleaseTagWildcardIdTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsReleaseTagWildcardId.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsReleaseTagWildcardId::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsReleaseTagWildcardId::value,
                "unknown-value");
    }
}
