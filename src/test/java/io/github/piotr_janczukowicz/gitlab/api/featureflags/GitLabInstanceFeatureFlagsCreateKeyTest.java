package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceFeatureFlagsCreateKeyTest
        extends AbstractClosedStringEnumTest<GitLabInstanceFeatureFlagsCreateKey> {

    GitLabInstanceFeatureFlagsCreateKeyTest() {
        super(
                GitLabInstanceFeatureFlagsCreateKey.class,
                GitLabInstanceFeatureFlagsCreateKey::of,
                GitLabInstanceFeatureFlagsCreateKey::value,
                "unknown-value");
    }
}
