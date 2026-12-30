package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserVisibilityTest extends AbstractClosedStringEnumTest<GitLabProjectCreateUserVisibility> {

    GitLabProjectCreateUserVisibilityTest() {
        super(
                GitLabProjectCreateUserVisibility.class,
                GitLabProjectCreateUserVisibility::of,
                GitLabProjectCreateUserVisibility::value,
                "unknown-value");
    }
}
