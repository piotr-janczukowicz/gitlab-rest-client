package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabVisibilityTest extends AbstractOpenStringEnumTest<GitLabVisibility> {

    GitLabVisibilityTest() {
        super(
                GitLabVisibility.class,
                GitLabVisibility::of,
                GitLabVisibility::value,
                "unknown-value",
                GitLabVisibility.UNRECOGNIZED);
    }
}
