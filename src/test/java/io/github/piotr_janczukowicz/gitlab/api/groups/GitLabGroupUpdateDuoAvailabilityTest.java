package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupUpdateDuoAvailabilityTest extends AbstractClosedStringEnumTest<GitLabGroupUpdateDuoAvailability> {

    GitLabGroupUpdateDuoAvailabilityTest() {
        super(
                GitLabGroupUpdateDuoAvailability.class,
                GitLabGroupUpdateDuoAvailability::of,
                GitLabGroupUpdateDuoAvailability::value,
                "unknown-value");
    }
}
