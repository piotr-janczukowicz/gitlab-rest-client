package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateInfrastructureAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateInfrastructureAccessLevel> {

    GitLabProjectUpdateInfrastructureAccessLevelTest() {
        super(
                GitLabProjectUpdateInfrastructureAccessLevel.class,
                GitLabProjectUpdateInfrastructureAccessLevel::of,
                GitLabProjectUpdateInfrastructureAccessLevel::value,
                "unknown-value");
    }
}
