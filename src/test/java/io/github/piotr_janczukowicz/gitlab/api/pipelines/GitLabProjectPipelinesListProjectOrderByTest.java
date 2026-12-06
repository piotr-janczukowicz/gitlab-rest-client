package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPipelinesListProjectOrderByTest
        extends AbstractClosedStringEnumTest<GitLabProjectPipelinesListProjectOrderBy> {

    GitLabProjectPipelinesListProjectOrderByTest() {
        super(
                GitLabProjectPipelinesListProjectOrderBy.class,
                GitLabProjectPipelinesListProjectOrderBy::of,
                GitLabProjectPipelinesListProjectOrderBy::value,
                "unknown-value");
    }
}
