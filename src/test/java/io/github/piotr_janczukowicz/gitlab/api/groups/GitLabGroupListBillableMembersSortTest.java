package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListBillableMembersSortTest extends AbstractClosedStringEnumTest<GitLabGroupListBillableMembersSort> {

    GitLabGroupListBillableMembersSortTest() {
        super(
                GitLabGroupListBillableMembersSort.class,
                GitLabGroupListBillableMembersSort::of,
                GitLabGroupListBillableMembersSort::value,
                "unknown-value");
    }
}
