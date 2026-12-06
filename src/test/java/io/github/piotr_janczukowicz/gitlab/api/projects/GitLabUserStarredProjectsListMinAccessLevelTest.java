package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabUserStarredProjectsListMinAccessLevelTest
        extends AbstractClosedEnumTest<GitLabUserStarredProjectsListMinAccessLevel, Integer> {

    GitLabUserStarredProjectsListMinAccessLevelTest() {
        super(
                GitLabUserStarredProjectsListMinAccessLevel.class,
                GitLabUserStarredProjectsListMinAccessLevel::of,
                GitLabUserStarredProjectsListMinAccessLevel::value,
                -12_345);
    }
}
