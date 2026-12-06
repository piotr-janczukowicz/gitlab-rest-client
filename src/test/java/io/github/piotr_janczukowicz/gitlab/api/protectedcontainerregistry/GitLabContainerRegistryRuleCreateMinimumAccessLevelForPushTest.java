package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabContainerRegistryRuleCreateMinimumAccessLevelForPushTest
        extends AbstractClosedStringEnumTest<GitLabContainerRegistryRuleCreateMinimumAccessLevelForPush> {

    GitLabContainerRegistryRuleCreateMinimumAccessLevelForPushTest() {
        super(
                GitLabContainerRegistryRuleCreateMinimumAccessLevelForPush.class,
                GitLabContainerRegistryRuleCreateMinimumAccessLevelForPush::of,
                GitLabContainerRegistryRuleCreateMinimumAccessLevelForPush::value,
                "unknown-value");
    }
}
