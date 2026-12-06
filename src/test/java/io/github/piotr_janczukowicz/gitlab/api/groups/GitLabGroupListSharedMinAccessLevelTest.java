package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupListSharedMinAccessLevelTest
        extends AbstractClosedEnumTest<GitLabGroupListSharedMinAccessLevel, Integer> {

    GitLabGroupListSharedMinAccessLevelTest() {
        super(
                GitLabGroupListSharedMinAccessLevel.class,
                GitLabGroupListSharedMinAccessLevel::of,
                GitLabGroupListSharedMinAccessLevel::value,
                -12_345);
    }
}
