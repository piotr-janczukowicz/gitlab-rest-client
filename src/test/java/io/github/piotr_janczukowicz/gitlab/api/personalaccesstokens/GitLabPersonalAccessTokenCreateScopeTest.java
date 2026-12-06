package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabPersonalAccessTokenCreateScopeTest
        extends AbstractClosedStringEnumTest<GitLabPersonalAccessTokenCreateScope> {

    GitLabPersonalAccessTokenCreateScopeTest() {
        super(
                GitLabPersonalAccessTokenCreateScope.class,
                GitLabPersonalAccessTokenCreateScope::of,
                GitLabPersonalAccessTokenCreateScope::value,
                "unknown-value");
    }
}
