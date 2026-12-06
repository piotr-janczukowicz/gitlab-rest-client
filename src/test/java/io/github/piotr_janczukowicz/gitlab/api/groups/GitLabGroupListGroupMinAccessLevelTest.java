package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupListGroupMinAccessLevelTest
        extends AbstractClosedEnumTest<GitLabGroupListGroupMinAccessLevel, Integer> {

    GitLabGroupListGroupMinAccessLevelTest() {
        super(
                GitLabGroupListGroupMinAccessLevel.class,
                GitLabGroupListGroupMinAccessLevel::of,
                GitLabGroupListGroupMinAccessLevel::value,
                -12_345);
    }
}
