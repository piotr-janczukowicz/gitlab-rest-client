package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabProjectListGroupsSharedMinAccessLevelTest
        extends AbstractClosedEnumTest<GitLabProjectListGroupsSharedMinAccessLevel, Integer> {

    GitLabProjectListGroupsSharedMinAccessLevelTest() {
        super(
                GitLabProjectListGroupsSharedMinAccessLevel.class,
                GitLabProjectListGroupsSharedMinAccessLevel::of,
                GitLabProjectListGroupsSharedMinAccessLevel::value,
                -12_345);
    }
}
