package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCodeSnippetsUpdateFileActionTest extends AbstractClosedStringEnumTest<GitLabCodeSnippetsUpdateFileAction> {

    GitLabCodeSnippetsUpdateFileActionTest() {
        super(
                GitLabCodeSnippetsUpdateFileAction.class,
                GitLabCodeSnippetsUpdateFileAction::of,
                GitLabCodeSnippetsUpdateFileAction::value,
                "unknown-value");
    }
}
