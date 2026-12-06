package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupListProjectsMinAccessLevelTest
        extends AbstractClosedEnumTest<GitLabGroupListProjectsMinAccessLevel, Integer> {

    GitLabGroupListProjectsMinAccessLevelTest() {
        super(
                GitLabGroupListProjectsMinAccessLevel.class,
                GitLabGroupListProjectsMinAccessLevel::of,
                GitLabGroupListProjectsMinAccessLevel::value,
                -12_345);
    }
}
