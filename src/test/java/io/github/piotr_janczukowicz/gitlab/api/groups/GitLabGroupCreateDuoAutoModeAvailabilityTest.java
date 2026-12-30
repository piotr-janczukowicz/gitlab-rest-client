package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupCreateDuoAutoModeAvailabilityTest
        extends AbstractClosedStringEnumTest<GitLabGroupCreateDuoAutoModeAvailability> {

    GitLabGroupCreateDuoAutoModeAvailabilityTest() {
        super(
                GitLabGroupCreateDuoAutoModeAvailability.class,
                GitLabGroupCreateDuoAutoModeAvailability::of,
                GitLabGroupCreateDuoAutoModeAvailability::value,
                "unknown-value");
    }
}
