package io.github.piotr_janczukowicz.gitlab.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceSearchListScopeTest extends AbstractClosedStringEnumTest<GitLabInstanceSearchListScope> {

    GitLabInstanceSearchListScopeTest() {
        super(
                GitLabInstanceSearchListScope.class,
                GitLabInstanceSearchListScope::of,
                GitLabInstanceSearchListScope::value,
                "unknown-value");
    }
}
