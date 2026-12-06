package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPipelinesListSortTest extends AbstractClosedStringEnumTest<GitLabProjectPipelinesListSort> {

    GitLabProjectPipelinesListSortTest() {
        super(
                GitLabProjectPipelinesListSort.class,
                GitLabProjectPipelinesListSort::of,
                GitLabProjectPipelinesListSort::value,
                "unknown-value");
    }
}
