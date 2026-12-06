package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateMlMlflowApiMlflowRunStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateMlMlflowApiMlflowRunStatus> {

    GitLabProjectUpdateMlMlflowApiMlflowRunStatusTest() {
        super(
                GitLabProjectUpdateMlMlflowApiMlflowRunStatus.class,
                GitLabProjectUpdateMlMlflowApiMlflowRunStatus::of,
                GitLabProjectUpdateMlMlflowApiMlflowRunStatus::value,
                "unknown-value");
    }
}
