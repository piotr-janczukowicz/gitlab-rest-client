package io.github.piotr_janczukowicz.gitlab.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectSearchListScopeTest extends AbstractClosedStringEnumTest<GitLabProjectSearchListScope> {

    GitLabProjectSearchListScopeTest() {
        super(
                GitLabProjectSearchListScope.class,
                GitLabProjectSearchListScope::of,
                GitLabProjectSearchListScope::value,
                "unknown-value");
    }
}
