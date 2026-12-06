package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceServiceAccountsListSortTest
        extends AbstractClosedStringEnumTest<GitLabInstanceServiceAccountsListSort> {

    GitLabInstanceServiceAccountsListSortTest() {
        super(
                GitLabInstanceServiceAccountsListSort.class,
                GitLabInstanceServiceAccountsListSort::of,
                GitLabInstanceServiceAccountsListSort::value,
                "unknown-value");
    }
}
