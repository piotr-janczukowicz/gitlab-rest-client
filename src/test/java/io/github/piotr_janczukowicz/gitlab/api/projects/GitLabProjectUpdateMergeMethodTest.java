package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateMergeMethodTest extends AbstractClosedStringEnumTest<GitLabProjectUpdateMergeMethod> {

    GitLabProjectUpdateMergeMethodTest() {
        super(
                GitLabProjectUpdateMergeMethod.class,
                GitLabProjectUpdateMergeMethod::of,
                GitLabProjectUpdateMergeMethod::value,
                "unknown-value");
    }
}
