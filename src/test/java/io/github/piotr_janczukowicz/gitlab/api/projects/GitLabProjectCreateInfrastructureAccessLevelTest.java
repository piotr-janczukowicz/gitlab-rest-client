package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateInfrastructureAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateInfrastructureAccessLevel> {

    GitLabProjectCreateInfrastructureAccessLevelTest() {
        super(
                GitLabProjectCreateInfrastructureAccessLevel.class,
                GitLabProjectCreateInfrastructureAccessLevel::of,
                GitLabProjectCreateInfrastructureAccessLevel::value,
                "unknown-value");
    }
}
