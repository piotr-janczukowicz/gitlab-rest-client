package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiRunnerJobExecutionStatusTest extends AbstractOpenStringEnumTest<GitLabCiRunnerJobExecutionStatus> {

    GitLabCiRunnerJobExecutionStatusTest() {
        super(
                GitLabCiRunnerJobExecutionStatus.class,
                GitLabCiRunnerJobExecutionStatus::of,
                GitLabCiRunnerJobExecutionStatus::value,
                "unknown-value",
                GitLabCiRunnerJobExecutionStatus.UNRECOGNIZED);
    }
}
