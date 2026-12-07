package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatusTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatus> {

    GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatusTest() {
        super(
                GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatus.class,
                GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatus::of,
                GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatus::value,
                "unknown-value");
    }
}
