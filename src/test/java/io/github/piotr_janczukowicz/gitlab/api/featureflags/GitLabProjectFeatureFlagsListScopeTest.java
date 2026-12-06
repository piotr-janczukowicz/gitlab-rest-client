package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectFeatureFlagsListScopeTest extends AbstractClosedStringEnumTest<GitLabProjectFeatureFlagsListScope> {

    GitLabProjectFeatureFlagsListScopeTest() {
        super(
                GitLabProjectFeatureFlagsListScope.class,
                GitLabProjectFeatureFlagsListScope::of,
                GitLabProjectFeatureFlagsListScope::value,
                "unknown-value");
    }
}
