package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabContainerRegistryRuleUpdateMinimumAccessLevelForDeleteTest
        extends AbstractClosedStringEnumTest<GitLabContainerRegistryRuleUpdateMinimumAccessLevelForDelete> {

    GitLabContainerRegistryRuleUpdateMinimumAccessLevelForDeleteTest() {
        super(
                GitLabContainerRegistryRuleUpdateMinimumAccessLevelForDelete.class,
                GitLabContainerRegistryRuleUpdateMinimumAccessLevelForDelete::of,
                GitLabContainerRegistryRuleUpdateMinimumAccessLevelForDelete::value,
                "unknown-value");
    }
}
