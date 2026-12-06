package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceJobsAuthorizeArtifactTypeTest
        extends AbstractClosedStringEnumTest<GitLabInstanceJobsAuthorizeArtifactType> {

    GitLabInstanceJobsAuthorizeArtifactTypeTest() {
        super(
                GitLabInstanceJobsAuthorizeArtifactType.class,
                GitLabInstanceJobsAuthorizeArtifactType::of,
                GitLabInstanceJobsAuthorizeArtifactType::value,
                "unknown-value");
    }
}
