package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPipelinesListProjectScopeTest
        extends AbstractClosedStringEnumTest<GitLabProjectPipelinesListProjectScope> {

    GitLabProjectPipelinesListProjectScopeTest() {
        super(
                GitLabProjectPipelinesListProjectScope.class,
                GitLabProjectPipelinesListProjectScope::of,
                GitLabProjectPipelinesListProjectScope::value,
                "unknown-value");
    }
}
