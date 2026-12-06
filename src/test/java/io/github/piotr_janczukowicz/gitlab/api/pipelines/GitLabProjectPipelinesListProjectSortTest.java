package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPipelinesListProjectSortTest
        extends AbstractClosedStringEnumTest<GitLabProjectPipelinesListProjectSort> {

    GitLabProjectPipelinesListProjectSortTest() {
        super(
                GitLabProjectPipelinesListProjectSort.class,
                GitLabProjectPipelinesListProjectSort::of,
                GitLabProjectPipelinesListProjectSort::value,
                "unknown-value");
    }
}
