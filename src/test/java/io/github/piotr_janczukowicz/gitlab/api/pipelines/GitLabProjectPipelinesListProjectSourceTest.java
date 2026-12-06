package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPipelinesListProjectSourceTest
        extends AbstractClosedStringEnumTest<GitLabProjectPipelinesListProjectSource> {

    GitLabProjectPipelinesListProjectSourceTest() {
        super(
                GitLabProjectPipelinesListProjectSource.class,
                GitLabProjectPipelinesListProjectSource::of,
                GitLabProjectPipelinesListProjectSource::value,
                "unknown-value");
    }
}
