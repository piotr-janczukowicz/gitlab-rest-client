package io.github.piotr_janczukowicz.gitlab.api.planlimits;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabPlanLimitsUpdateGitEgressLimitModeTest
        extends AbstractClosedStringEnumTest<GitLabPlanLimitsUpdateGitEgressLimitMode> {

    GitLabPlanLimitsUpdateGitEgressLimitModeTest() {
        super(
                GitLabPlanLimitsUpdateGitEgressLimitMode.class,
                GitLabPlanLimitsUpdateGitEgressLimitMode::of,
                GitLabPlanLimitsUpdateGitEgressLimitMode::value,
                "unknown-value");
    }
}
