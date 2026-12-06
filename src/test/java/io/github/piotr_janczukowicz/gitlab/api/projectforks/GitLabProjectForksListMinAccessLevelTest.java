package io.github.piotr_janczukowicz.gitlab.api.projectforks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabProjectForksListMinAccessLevelTest
        extends AbstractClosedEnumTest<GitLabProjectForksListMinAccessLevel, Integer> {

    GitLabProjectForksListMinAccessLevelTest() {
        super(
                GitLabProjectForksListMinAccessLevel.class,
                GitLabProjectForksListMinAccessLevel::of,
                GitLabProjectForksListMinAccessLevel::value,
                -12_345);
    }
}
