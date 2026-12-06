package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabContainerRegistryRuleUpdateMinimumAccessLevelForPushTest
        extends AbstractClosedStringEnumTest<GitLabContainerRegistryRuleUpdateMinimumAccessLevelForPush> {

    GitLabContainerRegistryRuleUpdateMinimumAccessLevelForPushTest() {
        super(
                GitLabContainerRegistryRuleUpdateMinimumAccessLevelForPush.class,
                GitLabContainerRegistryRuleUpdateMinimumAccessLevelForPush::of,
                GitLabContainerRegistryRuleUpdateMinimumAccessLevelForPush::value,
                "unknown-value");
    }
}
