package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListPackagesOrderByTest extends AbstractClosedStringEnumTest<GitLabGroupListPackagesOrderBy> {

    GitLabGroupListPackagesOrderByTest() {
        super(
                GitLabGroupListPackagesOrderBy.class,
                GitLabGroupListPackagesOrderBy::of,
                GitLabGroupListPackagesOrderBy::value,
                "unknown-value");
    }
}
