package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserMergeMethodTest extends AbstractClosedStringEnumTest<GitLabProjectCreateUserMergeMethod> {

    GitLabProjectCreateUserMergeMethodTest() {
        super(
                GitLabProjectCreateUserMergeMethod.class,
                GitLabProjectCreateUserMergeMethod::of,
                GitLabProjectCreateUserMergeMethod::value,
                "unknown-value");
    }
}
