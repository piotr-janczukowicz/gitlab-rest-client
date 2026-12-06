package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListGroupOrderByTest extends AbstractClosedStringEnumTest<GitLabGroupListGroupOrderBy> {

    GitLabGroupListGroupOrderByTest() {
        super(
                GitLabGroupListGroupOrderBy.class,
                GitLabGroupListGroupOrderBy::of,
                GitLabGroupListGroupOrderBy::value,
                "unknown-value");
    }
}
