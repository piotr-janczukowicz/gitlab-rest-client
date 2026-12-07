package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusHealthStatusTest
        extends AbstractClosedStringEnumTest<
                GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusHealthStatus> {

    GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusHealthStatusTest() {
        super(
                GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusHealthStatus.class,
                GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusHealthStatus::of,
                GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusHealthStatus::value,
                "unknown-value");
    }
}
