package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsOperationModeTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsOperationMode> {

    GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsOperationModeTest() {
        super(
                GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsOperationMode.class,
                GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsOperationMode::of,
                GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsOperationMode::value,
                "unknown-value");
    }
}
