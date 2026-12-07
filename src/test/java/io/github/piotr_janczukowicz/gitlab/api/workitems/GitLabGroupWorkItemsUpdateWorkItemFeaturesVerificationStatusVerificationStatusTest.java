package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatusTest
        extends AbstractClosedStringEnumTest<
                GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus> {

    GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatusTest() {
        super(
                GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus.class,
                GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus::of,
                GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus::value,
                "unknown-value");
    }
}
