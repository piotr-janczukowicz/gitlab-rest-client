package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatusTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatus> {

    GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatusTest() {
        super(
                GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatus.class,
                GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatus::of,
                GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatus::value,
                "unknown-value");
    }
}
