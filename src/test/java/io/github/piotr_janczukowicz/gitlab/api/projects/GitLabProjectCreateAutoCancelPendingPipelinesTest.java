package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateAutoCancelPendingPipelinesTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateAutoCancelPendingPipelines> {

    GitLabProjectCreateAutoCancelPendingPipelinesTest() {
        super(
                GitLabProjectCreateAutoCancelPendingPipelines.class,
                GitLabProjectCreateAutoCancelPendingPipelines::of,
                GitLabProjectCreateAutoCancelPendingPipelines::value,
                "unknown-value");
    }
}
