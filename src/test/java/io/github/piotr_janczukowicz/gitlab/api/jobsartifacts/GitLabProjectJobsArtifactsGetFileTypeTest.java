package io.github.piotr_janczukowicz.gitlab.api.jobsartifacts;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectJobsArtifactsGetFileTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectJobsArtifactsGetFileType> {

    GitLabProjectJobsArtifactsGetFileTypeTest() {
        super(
                GitLabProjectJobsArtifactsGetFileType.class,
                GitLabProjectJobsArtifactsGetFileType::of,
                GitLabProjectJobsArtifactsGetFileType::value,
                "unknown-value");
    }
}
