package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCommitsCreateCommitsActionActionTest
        extends AbstractClosedStringEnumTest<GitLabProjectCommitsCreateCommitsActionAction> {

    GitLabProjectCommitsCreateCommitsActionActionTest() {
        super(
                GitLabProjectCommitsCreateCommitsActionAction.class,
                GitLabProjectCommitsCreateCommitsActionAction::of,
                GitLabProjectCommitsCreateCommitsActionAction::value,
                "unknown-value");
    }
}
