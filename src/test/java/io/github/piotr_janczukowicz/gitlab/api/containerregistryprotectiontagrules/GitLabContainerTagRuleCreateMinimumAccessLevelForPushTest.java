package io.github.piotr_janczukowicz.gitlab.api.containerregistryprotectiontagrules;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabContainerTagRuleCreateMinimumAccessLevelForPushTest
        extends AbstractClosedStringEnumTest<GitLabContainerTagRuleCreateMinimumAccessLevelForPush> {

    GitLabContainerTagRuleCreateMinimumAccessLevelForPushTest() {
        super(
                GitLabContainerTagRuleCreateMinimumAccessLevelForPush.class,
                GitLabContainerTagRuleCreateMinimumAccessLevelForPush::of,
                GitLabContainerTagRuleCreateMinimumAccessLevelForPush::value,
                "unknown-value");
    }
}
