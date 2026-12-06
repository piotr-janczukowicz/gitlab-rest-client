package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabContainerRegistryRuleCreateMinimumAccessLevelForDeleteTest
        extends AbstractClosedStringEnumTest<GitLabContainerRegistryRuleCreateMinimumAccessLevelForDelete> {

    GitLabContainerRegistryRuleCreateMinimumAccessLevelForDeleteTest() {
        super(
                GitLabContainerRegistryRuleCreateMinimumAccessLevelForDelete.class,
                GitLabContainerRegistryRuleCreateMinimumAccessLevelForDelete::of,
                GitLabContainerRegistryRuleCreateMinimumAccessLevelForDelete::value,
                "unknown-value");
    }
}
