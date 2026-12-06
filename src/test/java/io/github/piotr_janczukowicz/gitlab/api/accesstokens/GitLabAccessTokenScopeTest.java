package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAccessTokenScopeTest extends AbstractClosedStringEnumTest<GitLabAccessTokenScope> {

    GitLabAccessTokenScopeTest() {
        super(GitLabAccessTokenScope.class, GitLabAccessTokenScope::of, GitLabAccessTokenScope::value, "unknown-value");
    }
}
