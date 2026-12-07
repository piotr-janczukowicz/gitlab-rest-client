package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsLinkedItemsLinkTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsLinkedItemsLinkType> {

    GitLabProjectWorkItemsListWorkItemsLinkedItemsLinkTypeTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsLinkedItemsLinkType.class,
                GitLabProjectWorkItemsListWorkItemsLinkedItemsLinkType::of,
                GitLabProjectWorkItemsListWorkItemsLinkedItemsLinkType::value,
                "unknown-value");
    }
}
