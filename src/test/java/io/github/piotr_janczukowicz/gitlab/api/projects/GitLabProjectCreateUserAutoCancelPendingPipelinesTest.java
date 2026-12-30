package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserAutoCancelPendingPipelinesTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserAutoCancelPendingPipelines> {

    GitLabProjectCreateUserAutoCancelPendingPipelinesTest() {
        super(
                GitLabProjectCreateUserAutoCancelPendingPipelines.class,
                GitLabProjectCreateUserAutoCancelPendingPipelines::of,
                GitLabProjectCreateUserAutoCancelPendingPipelines::value,
                "unknown-value");
    }
}
