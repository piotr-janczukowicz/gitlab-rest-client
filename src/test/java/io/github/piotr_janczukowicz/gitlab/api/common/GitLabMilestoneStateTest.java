package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMilestoneStateTest extends AbstractOpenStringEnumTest<GitLabMilestoneState> {

    GitLabMilestoneStateTest() {
        super(
                GitLabMilestoneState.class,
                GitLabMilestoneState::of,
                GitLabMilestoneState::value,
                "unknown-value",
                GitLabMilestoneState.UNRECOGNIZED);
    }
}
