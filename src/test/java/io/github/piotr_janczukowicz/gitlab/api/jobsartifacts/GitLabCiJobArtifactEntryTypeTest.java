package io.github.piotr_janczukowicz.gitlab.api.jobsartifacts;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiJobArtifactEntryTypeTest extends AbstractOpenStringEnumTest<GitLabCiJobArtifactEntryType> {

    GitLabCiJobArtifactEntryTypeTest() {
        super(
                GitLabCiJobArtifactEntryType.class,
                GitLabCiJobArtifactEntryType::of,
                GitLabCiJobArtifactEntryType::value,
                "unknown-value",
                GitLabCiJobArtifactEntryType.UNRECOGNIZED);
    }
}
