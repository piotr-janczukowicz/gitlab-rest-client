package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatusTest
        extends AbstractClosedStringEnumTest<
                GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus> {

    GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatusTest() {
        super(
                GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus.class,
                GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus::of,
                GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus::value,
                "unknown-value");
    }
}
