package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserInfrastructureAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserInfrastructureAccessLevel> {

    GitLabProjectCreateUserInfrastructureAccessLevelTest() {
        super(
                GitLabProjectCreateUserInfrastructureAccessLevel.class,
                GitLabProjectCreateUserInfrastructureAccessLevel::of,
                GitLabProjectCreateUserInfrastructureAccessLevel::value,
                "unknown-value");
    }
}
