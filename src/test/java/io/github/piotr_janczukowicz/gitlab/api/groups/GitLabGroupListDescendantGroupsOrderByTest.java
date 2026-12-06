package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListDescendantGroupsOrderByTest
        extends AbstractClosedStringEnumTest<GitLabGroupListDescendantGroupsOrderBy> {

    GitLabGroupListDescendantGroupsOrderByTest() {
        super(
                GitLabGroupListDescendantGroupsOrderBy.class,
                GitLabGroupListDescendantGroupsOrderBy::of,
                GitLabGroupListDescendantGroupsOrderBy::value,
                "unknown-value");
    }
}
