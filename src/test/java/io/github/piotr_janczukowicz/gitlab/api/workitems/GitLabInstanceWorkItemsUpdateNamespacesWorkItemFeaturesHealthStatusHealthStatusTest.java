package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusHealthStatusTest
        extends AbstractClosedStringEnumTest<
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusHealthStatus> {

    GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusHealthStatusTest() {
        super(
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusHealthStatus.class,
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusHealthStatus::of,
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusHealthStatus::value,
                "unknown-value");
    }
}
