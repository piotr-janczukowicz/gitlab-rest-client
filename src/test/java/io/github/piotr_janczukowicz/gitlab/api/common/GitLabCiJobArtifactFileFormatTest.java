package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiJobArtifactFileFormatTest extends AbstractOpenStringEnumTest<GitLabCiJobArtifactFileFormat> {

    GitLabCiJobArtifactFileFormatTest() {
        super(
                GitLabCiJobArtifactFileFormat.class,
                GitLabCiJobArtifactFileFormat::of,
                GitLabCiJobArtifactFileFormat::value,
                "unknown-value",
                GitLabCiJobArtifactFileFormat.UNRECOGNIZED);
    }
}
