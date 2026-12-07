package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWorkItemsFeaturesStatusStatusObjectCategoryTest
        extends AbstractOpenStringEnumTest<GitLabWorkItemsFeaturesStatusStatusObjectCategory> {

    GitLabWorkItemsFeaturesStatusStatusObjectCategoryTest() {
        super(
                GitLabWorkItemsFeaturesStatusStatusObjectCategory.class,
                GitLabWorkItemsFeaturesStatusStatusObjectCategory::of,
                GitLabWorkItemsFeaturesStatusStatusObjectCategory::value,
                "unknown-value",
                GitLabWorkItemsFeaturesStatusStatusObjectCategory.UNRECOGNIZED);
    }
}
