package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiRunnerManagerJobExecutionStatusTest
        extends AbstractOpenStringEnumTest<GitLabCiRunnerManagerJobExecutionStatus> {

    GitLabCiRunnerManagerJobExecutionStatusTest() {
        super(
                GitLabCiRunnerManagerJobExecutionStatus.class,
                GitLabCiRunnerManagerJobExecutionStatus::of,
                GitLabCiRunnerManagerJobExecutionStatus::value,
                "unknown-value",
                GitLabCiRunnerManagerJobExecutionStatus.UNRECOGNIZED);
    }
}
