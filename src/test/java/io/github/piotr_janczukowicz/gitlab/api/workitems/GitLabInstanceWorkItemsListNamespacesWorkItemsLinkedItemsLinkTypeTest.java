package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsLinkTypeTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsLinkType> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsLinkTypeTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsLinkType.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsLinkType::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsLinkType::value,
                "unknown-value");
    }
}
