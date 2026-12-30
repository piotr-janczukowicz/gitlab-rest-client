package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupUpdateDuoAutoModeAvailabilityTest
        extends AbstractClosedStringEnumTest<GitLabGroupUpdateDuoAutoModeAvailability> {

    GitLabGroupUpdateDuoAutoModeAvailabilityTest() {
        super(
                GitLabGroupUpdateDuoAutoModeAvailability.class,
                GitLabGroupUpdateDuoAutoModeAvailability::of,
                GitLabGroupUpdateDuoAutoModeAvailability::value,
                "unknown-value");
    }
}
