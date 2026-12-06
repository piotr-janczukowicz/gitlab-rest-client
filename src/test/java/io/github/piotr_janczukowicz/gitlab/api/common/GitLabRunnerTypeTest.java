package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabRunnerTypeTest extends AbstractOpenStringEnumTest<GitLabRunnerType> {

    GitLabRunnerTypeTest() {
        super(
                GitLabRunnerType.class,
                GitLabRunnerType::of,
                GitLabRunnerType::value,
                "unknown-value",
                GitLabRunnerType.UNRECOGNIZED);
    }
}
