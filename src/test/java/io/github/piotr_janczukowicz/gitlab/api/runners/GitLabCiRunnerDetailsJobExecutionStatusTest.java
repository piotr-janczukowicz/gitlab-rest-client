package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiRunnerDetailsJobExecutionStatusTest
        extends AbstractOpenStringEnumTest<GitLabCiRunnerDetailsJobExecutionStatus> {

    GitLabCiRunnerDetailsJobExecutionStatusTest() {
        super(
                GitLabCiRunnerDetailsJobExecutionStatus.class,
                GitLabCiRunnerDetailsJobExecutionStatus::of,
                GitLabCiRunnerDetailsJobExecutionStatus::value,
                "unknown-value",
                GitLabCiRunnerDetailsJobExecutionStatus.UNRECOGNIZED);
    }
}
