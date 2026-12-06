package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabVariableTypeTest extends AbstractOpenStringEnumTest<GitLabVariableType> {

    GitLabVariableTypeTest() {
        super(
                GitLabVariableType.class,
                GitLabVariableType::of,
                GitLabVariableType::value,
                "unknown-value",
                GitLabVariableType.UNRECOGNIZED);
    }
}
