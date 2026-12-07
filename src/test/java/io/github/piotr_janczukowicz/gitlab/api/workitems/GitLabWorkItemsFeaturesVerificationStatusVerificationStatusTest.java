package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWorkItemsFeaturesVerificationStatusVerificationStatusTest
        extends AbstractOpenStringEnumTest<GitLabWorkItemsFeaturesVerificationStatusVerificationStatus> {

    GitLabWorkItemsFeaturesVerificationStatusVerificationStatusTest() {
        super(
                GitLabWorkItemsFeaturesVerificationStatusVerificationStatus.class,
                GitLabWorkItemsFeaturesVerificationStatusVerificationStatus::of,
                GitLabWorkItemsFeaturesVerificationStatusVerificationStatus::value,
                "unknown-value",
                GitLabWorkItemsFeaturesVerificationStatusVerificationStatus.UNRECOGNIZED);
    }
}
