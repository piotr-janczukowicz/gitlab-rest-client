package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWorkItemsLinkedWorkItemLinkTypeTest
        extends AbstractOpenStringEnumTest<GitLabWorkItemsLinkedWorkItemLinkType> {

    GitLabWorkItemsLinkedWorkItemLinkTypeTest() {
        super(
                GitLabWorkItemsLinkedWorkItemLinkType.class,
                GitLabWorkItemsLinkedWorkItemLinkType::of,
                GitLabWorkItemsLinkedWorkItemLinkType::value,
                "unknown-value",
                GitLabWorkItemsLinkedWorkItemLinkType.UNRECOGNIZED);
    }
}
