package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupServiceAccountsListSortTest extends AbstractClosedStringEnumTest<GitLabGroupServiceAccountsListSort> {

    GitLabGroupServiceAccountsListSortTest() {
        super(
                GitLabGroupServiceAccountsListSort.class,
                GitLabGroupServiceAccountsListSort::of,
                GitLabGroupServiceAccountsListSort::value,
                "unknown-value");
    }
}
