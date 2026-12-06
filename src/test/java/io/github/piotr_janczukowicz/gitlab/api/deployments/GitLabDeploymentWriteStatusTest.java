package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDeploymentWriteStatusTest extends AbstractClosedStringEnumTest<GitLabDeploymentWriteStatus> {

    GitLabDeploymentWriteStatusTest() {
        super(
                GitLabDeploymentWriteStatus.class,
                GitLabDeploymentWriteStatus::of,
                GitLabDeploymentWriteStatus::value,
                "unknown-value");
    }
}
