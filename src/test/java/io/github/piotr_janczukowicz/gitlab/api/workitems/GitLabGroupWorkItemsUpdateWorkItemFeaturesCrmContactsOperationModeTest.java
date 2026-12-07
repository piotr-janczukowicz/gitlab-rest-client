package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsOperationModeTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsOperationMode> {

    GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsOperationModeTest() {
        super(
                GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsOperationMode.class,
                GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsOperationMode::of,
                GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsOperationMode::value,
                "unknown-value");
    }
}
