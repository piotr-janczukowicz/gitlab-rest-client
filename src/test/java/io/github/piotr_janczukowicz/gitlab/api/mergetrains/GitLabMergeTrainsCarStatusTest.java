package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMergeTrainsCarStatusTest extends AbstractOpenStringEnumTest<GitLabMergeTrainsCarStatus> {

    GitLabMergeTrainsCarStatusTest() {
        super(
                GitLabMergeTrainsCarStatus.class,
                GitLabMergeTrainsCarStatus::of,
                GitLabMergeTrainsCarStatus::value,
                "unknown-value",
                GitLabMergeTrainsCarStatus.UNRECOGNIZED);
    }
}
