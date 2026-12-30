package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupCreateDuoAvailabilityTest extends AbstractClosedStringEnumTest<GitLabGroupCreateDuoAvailability> {

    GitLabGroupCreateDuoAvailabilityTest() {
        super(
                GitLabGroupCreateDuoAvailability.class,
                GitLabGroupCreateDuoAvailability::of,
                GitLabGroupCreateDuoAvailability::value,
                "unknown-value");
    }
}
