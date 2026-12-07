package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatus> {

    GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatusTest() {
        super(
                GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatus.class,
                GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatus::of,
                GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatus::value,
                "unknown-value");
    }
}
