package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatusTest
        extends AbstractClosedStringEnumTest<
                GitLabProjectWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus> {

    GitLabProjectWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatusTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus.class,
                GitLabProjectWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus::of,
                GitLabProjectWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus::value,
                "unknown-value");
    }
}
