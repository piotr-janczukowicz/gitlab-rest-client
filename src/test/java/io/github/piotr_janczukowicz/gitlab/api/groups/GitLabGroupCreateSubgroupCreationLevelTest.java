package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupCreateSubgroupCreationLevelTest
        extends AbstractClosedStringEnumTest<GitLabGroupCreateSubgroupCreationLevel> {

    GitLabGroupCreateSubgroupCreationLevelTest() {
        super(
                GitLabGroupCreateSubgroupCreationLevel.class,
                GitLabGroupCreateSubgroupCreationLevel::of,
                GitLabGroupCreateSubgroupCreationLevel::value,
                "unknown-value");
    }
}
