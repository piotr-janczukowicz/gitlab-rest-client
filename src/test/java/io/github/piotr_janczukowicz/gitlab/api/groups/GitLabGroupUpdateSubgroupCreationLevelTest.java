package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupUpdateSubgroupCreationLevelTest
        extends AbstractClosedStringEnumTest<GitLabGroupUpdateSubgroupCreationLevel> {

    GitLabGroupUpdateSubgroupCreationLevelTest() {
        super(
                GitLabGroupUpdateSubgroupCreationLevel.class,
                GitLabGroupUpdateSubgroupCreationLevel::of,
                GitLabGroupUpdateSubgroupCreationLevel::value,
                "unknown-value");
    }
}
