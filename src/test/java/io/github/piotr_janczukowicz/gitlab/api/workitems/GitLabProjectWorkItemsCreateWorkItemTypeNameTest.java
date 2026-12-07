package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsCreateWorkItemTypeNameTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsCreateWorkItemTypeName> {

    GitLabProjectWorkItemsCreateWorkItemTypeNameTest() {
        super(
                GitLabProjectWorkItemsCreateWorkItemTypeName.class,
                GitLabProjectWorkItemsCreateWorkItemTypeName::of,
                GitLabProjectWorkItemsCreateWorkItemTypeName::value,
                "unknown-value");
    }
}
