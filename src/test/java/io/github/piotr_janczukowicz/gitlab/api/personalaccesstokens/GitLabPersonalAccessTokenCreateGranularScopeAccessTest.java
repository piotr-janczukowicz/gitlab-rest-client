package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabPersonalAccessTokenCreateGranularScopeAccessTest
        extends AbstractClosedStringEnumTest<GitLabPersonalAccessTokenCreateGranularScopeAccess> {

    GitLabPersonalAccessTokenCreateGranularScopeAccessTest() {
        super(
                GitLabPersonalAccessTokenCreateGranularScopeAccess.class,
                GitLabPersonalAccessTokenCreateGranularScopeAccess::of,
                GitLabPersonalAccessTokenCreateGranularScopeAccess::value,
                "unknown-value");
    }
}
