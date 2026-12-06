package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabProjectProtectedEnvironmentCreateApprovalRuleAccessLevelTest
        extends AbstractClosedEnumTest<GitLabProjectProtectedEnvironmentCreateApprovalRuleAccessLevel, Integer> {

    GitLabProjectProtectedEnvironmentCreateApprovalRuleAccessLevelTest() {
        super(
                GitLabProjectProtectedEnvironmentCreateApprovalRuleAccessLevel.class,
                GitLabProjectProtectedEnvironmentCreateApprovalRuleAccessLevel::of,
                GitLabProjectProtectedEnvironmentCreateApprovalRuleAccessLevel::value,
                -12_345);
    }
}
