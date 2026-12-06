package io.github.piotr_janczukowicz.gitlab.api.tags;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectTagsListOrderByTest extends AbstractClosedStringEnumTest<GitLabProjectTagsListOrderBy> {

    GitLabProjectTagsListOrderByTest() {
        super(
                GitLabProjectTagsListOrderBy.class,
                GitLabProjectTagsListOrderBy::of,
                GitLabProjectTagsListOrderBy::value,
                "unknown-value");
    }
}
