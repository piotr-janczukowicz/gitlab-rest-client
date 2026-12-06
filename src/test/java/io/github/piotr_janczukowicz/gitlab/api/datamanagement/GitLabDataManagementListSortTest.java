package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDataManagementListSortTest extends AbstractClosedStringEnumTest<GitLabDataManagementListSort> {

    GitLabDataManagementListSortTest() {
        super(
                GitLabDataManagementListSort.class,
                GitLabDataManagementListSort::of,
                GitLabDataManagementListSort::value,
                "unknown-value");
    }
}
