package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWorkItemsVerificationStatusWidgetVerificationStatusTest
        extends AbstractClosedStringEnumTest<GitLabWorkItemsVerificationStatusWidgetVerificationStatus> {

    GitLabWorkItemsVerificationStatusWidgetVerificationStatusTest() {
        super(
                GitLabWorkItemsVerificationStatusWidgetVerificationStatus.class,
                GitLabWorkItemsVerificationStatusWidgetVerificationStatus::of,
                GitLabWorkItemsVerificationStatusWidgetVerificationStatus::value,
                "unknown-value");
    }
}
