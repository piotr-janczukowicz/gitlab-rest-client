package io.github.piotr_janczukowicz.gitlab.api.projectforks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectForksListOrderByTest extends AbstractClosedStringEnumTest<GitLabProjectForksListOrderBy> {

    GitLabProjectForksListOrderByTest() {
        super(
                GitLabProjectForksListOrderBy.class,
                GitLabProjectForksListOrderBy::of,
                GitLabProjectForksListOrderBy::value,
                "unknown-value");
    }
}
