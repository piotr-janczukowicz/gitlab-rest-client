package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceRunnersCreateAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabInstanceRunnersCreateAccessLevel> {

    GitLabInstanceRunnersCreateAccessLevelTest() {
        super(
                GitLabInstanceRunnersCreateAccessLevel.class,
                GitLabInstanceRunnersCreateAccessLevel::of,
                GitLabInstanceRunnersCreateAccessLevel::value,
                "unknown-value");
    }
}
