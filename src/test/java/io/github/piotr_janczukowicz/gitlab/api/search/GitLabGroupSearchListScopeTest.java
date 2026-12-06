package io.github.piotr_janczukowicz.gitlab.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupSearchListScopeTest extends AbstractClosedStringEnumTest<GitLabGroupSearchListScope> {

    GitLabGroupSearchListScopeTest() {
        super(
                GitLabGroupSearchListScope.class,
                GitLabGroupSearchListScope::of,
                GitLabGroupSearchListScope::value,
                "unknown-value");
    }
}
