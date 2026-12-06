package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceJobsGetArtifactsDownloadModeTest
        extends AbstractClosedStringEnumTest<GitLabInstanceJobsGetArtifactsDownloadMode> {

    GitLabInstanceJobsGetArtifactsDownloadModeTest() {
        super(
                GitLabInstanceJobsGetArtifactsDownloadMode.class,
                GitLabInstanceJobsGetArtifactsDownloadMode::of,
                GitLabInstanceJobsGetArtifactsDownloadMode::value,
                "unknown-value");
    }
}
