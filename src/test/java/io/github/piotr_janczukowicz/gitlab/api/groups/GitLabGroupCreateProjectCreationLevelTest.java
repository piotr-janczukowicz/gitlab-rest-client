package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupCreateProjectCreationLevelTest
        extends AbstractClosedStringEnumTest<GitLabGroupCreateProjectCreationLevel> {

    GitLabGroupCreateProjectCreationLevelTest() {
        super(
                GitLabGroupCreateProjectCreationLevel.class,
                GitLabGroupCreateProjectCreationLevel::of,
                GitLabGroupCreateProjectCreationLevel::value,
                "unknown-value");
    }
}
