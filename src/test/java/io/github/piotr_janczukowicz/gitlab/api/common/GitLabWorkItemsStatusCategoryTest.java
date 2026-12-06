package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWorkItemsStatusCategoryTest extends AbstractOpenStringEnumTest<GitLabWorkItemsStatusCategory> {

    GitLabWorkItemsStatusCategoryTest() {
        super(
                GitLabWorkItemsStatusCategory.class,
                GitLabWorkItemsStatusCategory::of,
                GitLabWorkItemsStatusCategory::value,
                "unknown-value",
                GitLabWorkItemsStatusCategory.UNRECOGNIZED);
    }
}
