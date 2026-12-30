package io.github.piotr_janczukowicz.gitlab.api.planlimits;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabPlanLimitGitEgressLimitModeTest extends AbstractOpenStringEnumTest<GitLabPlanLimitGitEgressLimitMode> {

    GitLabPlanLimitGitEgressLimitModeTest() {
        super(
                GitLabPlanLimitGitEgressLimitMode.class,
                GitLabPlanLimitGitEgressLimitMode::of,
                GitLabPlanLimitGitEgressLimitMode::value,
                "unknown-value",
                GitLabPlanLimitGitEgressLimitMode.UNRECOGNIZED);
    }
}
