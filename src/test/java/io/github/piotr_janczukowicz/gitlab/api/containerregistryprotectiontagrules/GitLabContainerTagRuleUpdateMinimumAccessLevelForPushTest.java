package io.github.piotr_janczukowicz.gitlab.api.containerregistryprotectiontagrules;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabContainerTagRuleUpdateMinimumAccessLevelForPushTest
        extends AbstractClosedStringEnumTest<GitLabContainerTagRuleUpdateMinimumAccessLevelForPush> {

    GitLabContainerTagRuleUpdateMinimumAccessLevelForPushTest() {
        super(
                GitLabContainerTagRuleUpdateMinimumAccessLevelForPush.class,
                GitLabContainerTagRuleUpdateMinimumAccessLevelForPush::of,
                GitLabContainerTagRuleUpdateMinimumAccessLevelForPush::value,
                "unknown-value");
    }
}
