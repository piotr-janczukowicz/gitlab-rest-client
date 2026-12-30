package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupUpdateVisibilityTest extends AbstractClosedStringEnumTest<GitLabGroupUpdateVisibility> {

    GitLabGroupUpdateVisibilityTest() {
        super(
                GitLabGroupUpdateVisibility.class,
                GitLabGroupUpdateVisibility::of,
                GitLabGroupUpdateVisibility::value,
                "unknown-value");
    }
}
