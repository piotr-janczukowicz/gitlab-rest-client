package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupListProjectsSharedMinAccessLevelTest
        extends AbstractClosedEnumTest<GitLabGroupListProjectsSharedMinAccessLevel, Integer> {

    GitLabGroupListProjectsSharedMinAccessLevelTest() {
        super(
                GitLabGroupListProjectsSharedMinAccessLevel.class,
                GitLabGroupListProjectsSharedMinAccessLevel::of,
                GitLabGroupListProjectsSharedMinAccessLevel::value,
                -12_345);
    }
}
