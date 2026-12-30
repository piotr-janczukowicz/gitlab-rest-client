package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateMergeMethodTest extends AbstractClosedStringEnumTest<GitLabProjectCreateMergeMethod> {

    GitLabProjectCreateMergeMethodTest() {
        super(
                GitLabProjectCreateMergeMethod.class,
                GitLabProjectCreateMergeMethod::of,
                GitLabProjectCreateMergeMethod::value,
                "unknown-value");
    }
}
