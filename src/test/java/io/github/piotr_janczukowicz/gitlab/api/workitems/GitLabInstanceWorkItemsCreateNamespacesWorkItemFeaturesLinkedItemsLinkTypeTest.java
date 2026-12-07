package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsLinkTypeTest
        extends AbstractClosedStringEnumTest<
                GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsLinkType> {

    GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsLinkTypeTest() {
        super(
                GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsLinkType.class,
                GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsLinkType::of,
                GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsLinkType::value,
                "unknown-value");
    }
}
