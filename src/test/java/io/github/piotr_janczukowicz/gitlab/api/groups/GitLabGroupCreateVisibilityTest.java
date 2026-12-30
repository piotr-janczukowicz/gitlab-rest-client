package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupCreateVisibilityTest extends AbstractClosedStringEnumTest<GitLabGroupCreateVisibility> {

    GitLabGroupCreateVisibilityTest() {
        super(
                GitLabGroupCreateVisibility.class,
                GitLabGroupCreateVisibility::of,
                GitLabGroupCreateVisibility::value,
                "unknown-value");
    }
}
