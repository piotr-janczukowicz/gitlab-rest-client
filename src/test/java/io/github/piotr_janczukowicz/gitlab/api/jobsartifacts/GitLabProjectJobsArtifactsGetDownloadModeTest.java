package io.github.piotr_janczukowicz.gitlab.api.jobsartifacts;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectJobsArtifactsGetDownloadModeTest
        extends AbstractClosedStringEnumTest<GitLabProjectJobsArtifactsGetDownloadMode> {

    GitLabProjectJobsArtifactsGetDownloadModeTest() {
        super(
                GitLabProjectJobsArtifactsGetDownloadMode.class,
                GitLabProjectJobsArtifactsGetDownloadMode::of,
                GitLabProjectJobsArtifactsGetDownloadMode::value,
                "unknown-value");
    }
}
