package io.github.piotr_janczukowicz.gitlab.api.planlimits;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabPlanLimitsGetPlanNameTest extends AbstractClosedStringEnumTest<GitLabPlanLimitsGetPlanName> {

    GitLabPlanLimitsGetPlanNameTest() {
        super(
                GitLabPlanLimitsGetPlanName.class,
                GitLabPlanLimitsGetPlanName::of,
                GitLabPlanLimitsGetPlanName::value,
                "unknown-value");
    }
}
