package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectServiceAccountsListSortTest
        extends AbstractClosedStringEnumTest<GitLabProjectServiceAccountsListSort> {

    GitLabProjectServiceAccountsListSortTest() {
        super(
                GitLabProjectServiceAccountsListSort.class,
                GitLabProjectServiceAccountsListSort::of,
                GitLabProjectServiceAccountsListSort::value,
                "unknown-value");
    }
}
