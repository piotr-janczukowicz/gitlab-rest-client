package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDeploymentStatusTest extends AbstractOpenStringEnumTest<GitLabDeploymentStatus> {

    GitLabDeploymentStatusTest() {
        super(
                GitLabDeploymentStatus.class,
                GitLabDeploymentStatus::of,
                GitLabDeploymentStatus::value,
                "unknown-value",
                GitLabDeploymentStatus.UNRECOGNIZED);
    }
}
