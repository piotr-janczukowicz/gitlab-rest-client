package io.github.piotr_janczukowicz.gitlab.api.projectsnippets;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectSnippetsUpdateFileActionTest
        extends AbstractClosedStringEnumTest<GitLabProjectSnippetsUpdateFileAction> {

    GitLabProjectSnippetsUpdateFileActionTest() {
        super(
                GitLabProjectSnippetsUpdateFileAction.class,
                GitLabProjectSnippetsUpdateFileAction::of,
                GitLabProjectSnippetsUpdateFileAction::value,
                "unknown-value");
    }
}
