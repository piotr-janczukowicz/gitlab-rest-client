package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectMergeTrainsListScopeTest extends AbstractClosedStringEnumTest<GitLabProjectMergeTrainsListScope> {

    GitLabProjectMergeTrainsListScopeTest() {
        super(
                GitLabProjectMergeTrainsListScope.class,
                GitLabProjectMergeTrainsListScope::of,
                GitLabProjectMergeTrainsListScope::value,
                "unknown-value");
    }
}
