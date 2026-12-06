package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectHousekeepingTaskTest extends AbstractClosedStringEnumTest<GitLabProjectHousekeepingTask> {

    GitLabProjectHousekeepingTaskTest() {
        super(
                GitLabProjectHousekeepingTask.class,
                GitLabProjectHousekeepingTask::of,
                GitLabProjectHousekeepingTask::value,
                "unknown-value");
    }
}
