package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUsersCreateImpersonationTokenGranularScopeAccessTest
        extends AbstractClosedStringEnumTest<GitLabUsersCreateImpersonationTokenGranularScopeAccess> {

    GitLabUsersCreateImpersonationTokenGranularScopeAccessTest() {
        super(
                GitLabUsersCreateImpersonationTokenGranularScopeAccess.class,
                GitLabUsersCreateImpersonationTokenGranularScopeAccess::of,
                GitLabUsersCreateImpersonationTokenGranularScopeAccess::value,
                "unknown-value");
    }
}
