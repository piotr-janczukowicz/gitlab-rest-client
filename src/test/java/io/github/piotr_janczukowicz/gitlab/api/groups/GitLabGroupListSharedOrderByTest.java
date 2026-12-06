package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListSharedOrderByTest extends AbstractClosedStringEnumTest<GitLabGroupListSharedOrderBy> {

    GitLabGroupListSharedOrderByTest() {
        super(
                GitLabGroupListSharedOrderBy.class,
                GitLabGroupListSharedOrderBy::of,
                GitLabGroupListSharedOrderBy::value,
                "unknown-value");
    }
}
