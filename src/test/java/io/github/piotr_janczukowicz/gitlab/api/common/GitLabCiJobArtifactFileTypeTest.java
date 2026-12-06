package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiJobArtifactFileTypeTest extends AbstractOpenStringEnumTest<GitLabCiJobArtifactFileType> {

    GitLabCiJobArtifactFileTypeTest() {
        super(
                GitLabCiJobArtifactFileType.class,
                GitLabCiJobArtifactFileType::of,
                GitLabCiJobArtifactFileType::value,
                "unknown-value",
                GitLabCiJobArtifactFileType.UNRECOGNIZED);
    }
}
