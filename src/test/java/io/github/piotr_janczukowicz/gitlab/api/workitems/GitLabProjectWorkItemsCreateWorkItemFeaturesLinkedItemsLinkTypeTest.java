package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsLinkTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsLinkType> {

    GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsLinkTypeTest() {
        super(
                GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsLinkType.class,
                GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsLinkType::of,
                GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsLinkType::value,
                "unknown-value");
    }
}
