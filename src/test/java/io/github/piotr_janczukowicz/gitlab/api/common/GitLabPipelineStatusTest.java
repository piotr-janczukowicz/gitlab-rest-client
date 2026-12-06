package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabPipelineStatusTest extends AbstractOpenStringEnumTest<GitLabPipelineStatus> {

    GitLabPipelineStatusTest() {
        super(
                GitLabPipelineStatus.class,
                GitLabPipelineStatus::of,
                GitLabPipelineStatus::value,
                "unknown-value",
                GitLabPipelineStatus.UNRECOGNIZED);
    }
}
