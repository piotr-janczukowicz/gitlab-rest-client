package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCommitsCreateStateTest extends AbstractClosedStringEnumTest<GitLabProjectCommitsCreateState> {

    GitLabProjectCommitsCreateStateTest() {
        super(
                GitLabProjectCommitsCreateState.class,
                GitLabProjectCommitsCreateState::of,
                GitLabProjectCommitsCreateState::value,
                "unknown-value");
    }
}
