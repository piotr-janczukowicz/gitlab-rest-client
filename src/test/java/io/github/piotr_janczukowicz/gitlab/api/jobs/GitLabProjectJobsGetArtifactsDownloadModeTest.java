package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectJobsGetArtifactsDownloadModeTest
        extends AbstractClosedStringEnumTest<GitLabProjectJobsGetArtifactsDownloadMode> {

    GitLabProjectJobsGetArtifactsDownloadModeTest() {
        super(
                GitLabProjectJobsGetArtifactsDownloadMode.class,
                GitLabProjectJobsGetArtifactsDownloadMode::of,
                GitLabProjectJobsGetArtifactsDownloadMode::value,
                "unknown-value");
    }
}
