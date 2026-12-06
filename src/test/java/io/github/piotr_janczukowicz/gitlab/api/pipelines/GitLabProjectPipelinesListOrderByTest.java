package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPipelinesListOrderByTest extends AbstractClosedStringEnumTest<GitLabProjectPipelinesListOrderBy> {

    GitLabProjectPipelinesListOrderByTest() {
        super(
                GitLabProjectPipelinesListOrderBy.class,
                GitLabProjectPipelinesListOrderBy::of,
                GitLabProjectPipelinesListOrderBy::value,
                "unknown-value");
    }
}
