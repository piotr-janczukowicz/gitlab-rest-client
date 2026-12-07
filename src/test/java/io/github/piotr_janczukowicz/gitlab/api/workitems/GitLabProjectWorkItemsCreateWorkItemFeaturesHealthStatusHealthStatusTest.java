package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatus> {

    GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatusTest() {
        super(
                GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatus.class,
                GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatus::of,
                GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatus::value,
                "unknown-value");
    }
}
