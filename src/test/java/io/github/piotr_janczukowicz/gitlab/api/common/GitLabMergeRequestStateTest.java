package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMergeRequestStateTest extends AbstractOpenStringEnumTest<GitLabMergeRequestState> {

    GitLabMergeRequestStateTest() {
        super(
                GitLabMergeRequestState.class,
                GitLabMergeRequestState::of,
                GitLabMergeRequestState::value,
                "unknown-value",
                GitLabMergeRequestState.UNRECOGNIZED);
    }
}
