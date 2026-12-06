package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPipelineSchedulesListPipelinesScopeTest
        extends AbstractClosedStringEnumTest<GitLabProjectPipelineSchedulesListPipelinesScope> {

    GitLabProjectPipelineSchedulesListPipelinesScopeTest() {
        super(
                GitLabProjectPipelineSchedulesListPipelinesScope.class,
                GitLabProjectPipelineSchedulesListPipelinesScope::of,
                GitLabProjectPipelineSchedulesListPipelinesScope::value,
                "unknown-value");
    }
}
