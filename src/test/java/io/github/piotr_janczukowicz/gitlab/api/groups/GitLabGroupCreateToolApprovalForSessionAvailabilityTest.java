package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupCreateToolApprovalForSessionAvailabilityTest
        extends AbstractClosedStringEnumTest<GitLabGroupCreateToolApprovalForSessionAvailability> {

    GitLabGroupCreateToolApprovalForSessionAvailabilityTest() {
        super(
                GitLabGroupCreateToolApprovalForSessionAvailability.class,
                GitLabGroupCreateToolApprovalForSessionAvailability::of,
                GitLabGroupCreateToolApprovalForSessionAvailability::value,
                "unknown-value");
    }
}
