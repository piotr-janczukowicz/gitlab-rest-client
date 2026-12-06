package io.github.piotr_janczukowicz.gitlab.api.planlimits;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabPlanLimitsUpdatePlanNameTest extends AbstractClosedStringEnumTest<GitLabPlanLimitsUpdatePlanName> {

    GitLabPlanLimitsUpdatePlanNameTest() {
        super(
                GitLabPlanLimitsUpdatePlanName.class,
                GitLabPlanLimitsUpdatePlanName::of,
                GitLabPlanLimitsUpdatePlanName::value,
                "unknown-value");
    }
}
