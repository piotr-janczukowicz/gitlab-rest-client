package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkTypeTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType> {

    GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkTypeTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType.class,
                GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType::of,
                GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType::value,
                "unknown-value");
    }
}
