package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabEnvironmentTierTest extends AbstractOpenStringEnumTest<GitLabEnvironmentTier> {

    GitLabEnvironmentTierTest() {
        super(
                GitLabEnvironmentTier.class,
                GitLabEnvironmentTier::of,
                GitLabEnvironmentTier::value,
                "unknown-value",
                GitLabEnvironmentTier.UNRECOGNIZED);
    }
}
