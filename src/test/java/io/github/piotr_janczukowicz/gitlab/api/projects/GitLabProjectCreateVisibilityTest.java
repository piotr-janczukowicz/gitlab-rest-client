package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateVisibilityTest extends AbstractClosedStringEnumTest<GitLabProjectCreateVisibility> {

    GitLabProjectCreateVisibilityTest() {
        super(
                GitLabProjectCreateVisibility.class,
                GitLabProjectCreateVisibility::of,
                GitLabProjectCreateVisibility::value,
                "unknown-value");
    }
}
