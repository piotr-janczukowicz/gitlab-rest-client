package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupProtectedEnvironmentUpdateApprovalRuleAccessLevelTest
        extends AbstractClosedEnumTest<GitLabGroupProtectedEnvironmentUpdateApprovalRuleAccessLevel, Integer> {

    GitLabGroupProtectedEnvironmentUpdateApprovalRuleAccessLevelTest() {
        super(
                GitLabGroupProtectedEnvironmentUpdateApprovalRuleAccessLevel.class,
                GitLabGroupProtectedEnvironmentUpdateApprovalRuleAccessLevel::of,
                GitLabGroupProtectedEnvironmentUpdateApprovalRuleAccessLevel::value,
                -12_345);
    }
}
