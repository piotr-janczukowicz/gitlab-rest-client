package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupServiceAccountsListOrderByTest
        extends AbstractClosedStringEnumTest<GitLabGroupServiceAccountsListOrderBy> {

    GitLabGroupServiceAccountsListOrderByTest() {
        super(
                GitLabGroupServiceAccountsListOrderBy.class,
                GitLabGroupServiceAccountsListOrderBy::of,
                GitLabGroupServiceAccountsListOrderBy::value,
                "unknown-value");
    }
}
