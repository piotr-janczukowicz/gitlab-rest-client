package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupListMinAccessLevelTest extends AbstractClosedEnumTest<GitLabGroupListMinAccessLevel, Integer> {

    GitLabGroupListMinAccessLevelTest() {
        super(
                GitLabGroupListMinAccessLevel.class,
                GitLabGroupListMinAccessLevel::of,
                GitLabGroupListMinAccessLevel::value,
                -12_345);
    }
}
