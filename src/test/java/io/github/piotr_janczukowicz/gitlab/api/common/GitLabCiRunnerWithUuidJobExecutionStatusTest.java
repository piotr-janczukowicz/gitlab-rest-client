package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiRunnerWithUuidJobExecutionStatusTest
        extends AbstractOpenStringEnumTest<GitLabCiRunnerWithUuidJobExecutionStatus> {

    GitLabCiRunnerWithUuidJobExecutionStatusTest() {
        super(
                GitLabCiRunnerWithUuidJobExecutionStatus.class,
                GitLabCiRunnerWithUuidJobExecutionStatus::of,
                GitLabCiRunnerWithUuidJobExecutionStatus::value,
                "unknown-value",
                GitLabCiRunnerWithUuidJobExecutionStatus.UNRECOGNIZED);
    }
}
