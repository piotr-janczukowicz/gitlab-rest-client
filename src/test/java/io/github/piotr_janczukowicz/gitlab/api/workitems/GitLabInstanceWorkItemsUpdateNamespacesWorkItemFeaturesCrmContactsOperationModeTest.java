package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsOperationModeTest
        extends AbstractClosedStringEnumTest<
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsOperationMode> {

    GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsOperationModeTest() {
        super(
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsOperationMode.class,
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsOperationMode::of,
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsOperationMode::value,
                "unknown-value");
    }
}
