package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceRunnersUpdateAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabInstanceRunnersUpdateAccessLevel> {

    GitLabInstanceRunnersUpdateAccessLevelTest() {
        super(
                GitLabInstanceRunnersUpdateAccessLevel.class,
                GitLabInstanceRunnersUpdateAccessLevel::of,
                GitLabInstanceRunnersUpdateAccessLevel::value,
                "unknown-value");
    }
}
