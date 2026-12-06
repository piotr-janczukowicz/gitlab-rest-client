package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabProjectListMinAccessLevelTest extends AbstractClosedEnumTest<GitLabProjectListMinAccessLevel, Integer> {

    GitLabProjectListMinAccessLevelTest() {
        super(
                GitLabProjectListMinAccessLevel.class,
                GitLabProjectListMinAccessLevel::of,
                GitLabProjectListMinAccessLevel::value,
                -12_345);
    }
}
