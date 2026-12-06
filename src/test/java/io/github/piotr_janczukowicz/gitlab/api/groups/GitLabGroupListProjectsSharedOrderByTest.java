package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListProjectsSharedOrderByTest
        extends AbstractClosedStringEnumTest<GitLabGroupListProjectsSharedOrderBy> {

    GitLabGroupListProjectsSharedOrderByTest() {
        super(
                GitLabGroupListProjectsSharedOrderBy.class,
                GitLabGroupListProjectsSharedOrderBy::of,
                GitLabGroupListProjectsSharedOrderBy::value,
                "unknown-value");
    }
}
