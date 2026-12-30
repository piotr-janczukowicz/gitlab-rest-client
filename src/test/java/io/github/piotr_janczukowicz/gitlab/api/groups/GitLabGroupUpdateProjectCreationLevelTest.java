package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupUpdateProjectCreationLevelTest
        extends AbstractClosedStringEnumTest<GitLabGroupUpdateProjectCreationLevel> {

    GitLabGroupUpdateProjectCreationLevelTest() {
        super(
                GitLabGroupUpdateProjectCreationLevel.class,
                GitLabGroupUpdateProjectCreationLevel::of,
                GitLabGroupUpdateProjectCreationLevel::value,
                "unknown-value");
    }
}
