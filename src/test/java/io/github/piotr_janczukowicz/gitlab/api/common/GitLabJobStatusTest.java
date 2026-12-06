package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabJobStatusTest extends AbstractOpenStringEnumTest<GitLabJobStatus> {

    GitLabJobStatusTest() {
        super(
                GitLabJobStatus.class,
                GitLabJobStatus::of,
                GitLabJobStatus::value,
                "unknown-value",
                GitLabJobStatus.UNRECOGNIZED);
    }
}
