package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceServiceAccountsListOrderByTest
        extends AbstractClosedStringEnumTest<GitLabInstanceServiceAccountsListOrderBy> {

    GitLabInstanceServiceAccountsListOrderByTest() {
        super(
                GitLabInstanceServiceAccountsListOrderBy.class,
                GitLabInstanceServiceAccountsListOrderBy::of,
                GitLabInstanceServiceAccountsListOrderBy::value,
                "unknown-value");
    }
}
