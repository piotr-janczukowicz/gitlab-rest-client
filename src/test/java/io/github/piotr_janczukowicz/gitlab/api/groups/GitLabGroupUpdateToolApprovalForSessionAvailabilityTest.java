package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupUpdateToolApprovalForSessionAvailabilityTest
        extends AbstractClosedStringEnumTest<GitLabGroupUpdateToolApprovalForSessionAvailability> {

    GitLabGroupUpdateToolApprovalForSessionAvailabilityTest() {
        super(
                GitLabGroupUpdateToolApprovalForSessionAvailability.class,
                GitLabGroupUpdateToolApprovalForSessionAvailability::of,
                GitLabGroupUpdateToolApprovalForSessionAvailability::value,
                "unknown-value");
    }
}
