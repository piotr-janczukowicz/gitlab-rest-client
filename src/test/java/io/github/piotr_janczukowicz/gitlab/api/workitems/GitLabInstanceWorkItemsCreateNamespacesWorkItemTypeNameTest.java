package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsCreateNamespacesWorkItemTypeNameTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsCreateNamespacesWorkItemTypeName> {

    GitLabInstanceWorkItemsCreateNamespacesWorkItemTypeNameTest() {
        super(
                GitLabInstanceWorkItemsCreateNamespacesWorkItemTypeName.class,
                GitLabInstanceWorkItemsCreateNamespacesWorkItemTypeName::of,
                GitLabInstanceWorkItemsCreateNamespacesWorkItemTypeName::value,
                "unknown-value");
    }
}
