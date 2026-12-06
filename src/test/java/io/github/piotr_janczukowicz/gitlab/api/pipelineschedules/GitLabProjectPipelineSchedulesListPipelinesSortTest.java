package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPipelineSchedulesListPipelinesSortTest
        extends AbstractClosedStringEnumTest<GitLabProjectPipelineSchedulesListPipelinesSort> {

    GitLabProjectPipelineSchedulesListPipelinesSortTest() {
        super(
                GitLabProjectPipelineSchedulesListPipelinesSort.class,
                GitLabProjectPipelineSchedulesListPipelinesSort::of,
                GitLabProjectPipelineSchedulesListPipelinesSort::value,
                "unknown-value");
    }
}
