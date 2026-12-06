package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabUserProjectsListMinAccessLevelTest
        extends AbstractClosedEnumTest<GitLabUserProjectsListMinAccessLevel, Integer> {

    GitLabUserProjectsListMinAccessLevelTest() {
        super(
                GitLabUserProjectsListMinAccessLevel.class,
                GitLabUserProjectsListMinAccessLevel::of,
                GitLabUserProjectsListMinAccessLevel::value,
                -12_345);
    }
}
