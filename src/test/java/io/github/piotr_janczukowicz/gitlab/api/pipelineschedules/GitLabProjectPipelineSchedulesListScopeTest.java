package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPipelineSchedulesListScopeTest
        extends AbstractClosedStringEnumTest<GitLabProjectPipelineSchedulesListScope> {

    GitLabProjectPipelineSchedulesListScopeTest() {
        super(
                GitLabProjectPipelineSchedulesListScope.class,
                GitLabProjectPipelineSchedulesListScope::of,
                GitLabProjectPipelineSchedulesListScope::value,
                "unknown-value");
    }
}
