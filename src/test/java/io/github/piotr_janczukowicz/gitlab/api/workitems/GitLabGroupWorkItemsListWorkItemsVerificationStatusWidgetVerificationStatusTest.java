package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatusTest
        extends AbstractClosedStringEnumTest<
                GitLabGroupWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus> {

    GitLabGroupWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatusTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus.class,
                GitLabGroupWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus::of,
                GitLabGroupWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus::value,
                "unknown-value");
    }
}
