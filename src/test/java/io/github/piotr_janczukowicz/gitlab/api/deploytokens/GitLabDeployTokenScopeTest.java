package io.github.piotr_janczukowicz.gitlab.api.deploytokens;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDeployTokenScopeTest extends AbstractClosedStringEnumTest<GitLabDeployTokenScope> {

    GitLabDeployTokenScopeTest() {
        super(GitLabDeployTokenScope.class, GitLabDeployTokenScope::of, GitLabDeployTokenScope::value, "unknown-value");
    }
}
