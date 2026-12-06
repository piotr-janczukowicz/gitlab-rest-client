package io.github.piotr_janczukowicz.gitlab.api.containerregistryprotectiontagrules;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabContainerTagRuleCreateMinimumAccessLevelForDeleteTest
        extends AbstractClosedStringEnumTest<GitLabContainerTagRuleCreateMinimumAccessLevelForDelete> {

    GitLabContainerTagRuleCreateMinimumAccessLevelForDeleteTest() {
        super(
                GitLabContainerTagRuleCreateMinimumAccessLevelForDelete.class,
                GitLabContainerTagRuleCreateMinimumAccessLevelForDelete::of,
                GitLabContainerTagRuleCreateMinimumAccessLevelForDelete::value,
                "unknown-value");
    }
}
