package io.github.piotr_janczukowicz.gitlab.api.containerregistryprotectiontagrules;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabContainerTagRuleUpdateMinimumAccessLevelForDeleteTest
        extends AbstractClosedStringEnumTest<GitLabContainerTagRuleUpdateMinimumAccessLevelForDelete> {

    GitLabContainerTagRuleUpdateMinimumAccessLevelForDeleteTest() {
        super(
                GitLabContainerTagRuleUpdateMinimumAccessLevelForDelete.class,
                GitLabContainerTagRuleUpdateMinimumAccessLevelForDelete::of,
                GitLabContainerTagRuleUpdateMinimumAccessLevelForDelete::value,
                "unknown-value");
    }
}
