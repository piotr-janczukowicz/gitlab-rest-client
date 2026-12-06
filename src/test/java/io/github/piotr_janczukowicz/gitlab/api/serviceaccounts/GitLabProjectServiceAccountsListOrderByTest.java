package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectServiceAccountsListOrderByTest
        extends AbstractClosedStringEnumTest<GitLabProjectServiceAccountsListOrderBy> {

    GitLabProjectServiceAccountsListOrderByTest() {
        super(
                GitLabProjectServiceAccountsListOrderBy.class,
                GitLabProjectServiceAccountsListOrderBy::of,
                GitLabProjectServiceAccountsListOrderBy::value,
                "unknown-value");
    }
}
