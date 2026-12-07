package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsLinkTypeTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsLinkType> {

    GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsLinkTypeTest() {
        super(
                GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsLinkType.class,
                GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsLinkType::of,
                GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsLinkType::value,
                "unknown-value");
    }
}
