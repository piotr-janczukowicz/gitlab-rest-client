package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateAutoCancelPendingPipelinesTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateAutoCancelPendingPipelines> {

    GitLabProjectUpdateAutoCancelPendingPipelinesTest() {
        super(
                GitLabProjectUpdateAutoCancelPendingPipelines.class,
                GitLabProjectUpdateAutoCancelPendingPipelines::of,
                GitLabProjectUpdateAutoCancelPendingPipelines::value,
                "unknown-value");
    }
}
