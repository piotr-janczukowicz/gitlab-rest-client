package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListProjectsOrderByTest extends AbstractClosedStringEnumTest<GitLabGroupListProjectsOrderBy> {

    GitLabGroupListProjectsOrderByTest() {
        super(
                GitLabGroupListProjectsOrderBy.class,
                GitLabGroupListProjectsOrderBy::of,
                GitLabGroupListProjectsOrderBy::value,
                "unknown-value");
    }
}
