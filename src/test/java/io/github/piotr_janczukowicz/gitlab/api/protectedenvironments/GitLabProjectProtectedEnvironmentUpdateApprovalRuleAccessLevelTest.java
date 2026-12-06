package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabProjectProtectedEnvironmentUpdateApprovalRuleAccessLevelTest
        extends AbstractClosedEnumTest<GitLabProjectProtectedEnvironmentUpdateApprovalRuleAccessLevel, Integer> {

    GitLabProjectProtectedEnvironmentUpdateApprovalRuleAccessLevelTest() {
        super(
                GitLabProjectProtectedEnvironmentUpdateApprovalRuleAccessLevel.class,
                GitLabProjectProtectedEnvironmentUpdateApprovalRuleAccessLevel::of,
                GitLabProjectProtectedEnvironmentUpdateApprovalRuleAccessLevel::value,
                -12_345);
    }
}
