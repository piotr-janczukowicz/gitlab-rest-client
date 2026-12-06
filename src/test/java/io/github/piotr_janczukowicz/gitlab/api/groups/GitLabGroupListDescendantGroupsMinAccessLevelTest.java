package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupListDescendantGroupsMinAccessLevelTest
        extends AbstractClosedEnumTest<GitLabGroupListDescendantGroupsMinAccessLevel, Integer> {

    GitLabGroupListDescendantGroupsMinAccessLevelTest() {
        super(
                GitLabGroupListDescendantGroupsMinAccessLevel.class,
                GitLabGroupListDescendantGroupsMinAccessLevel::of,
                GitLabGroupListDescendantGroupsMinAccessLevel::value,
                -12_345);
    }
}
