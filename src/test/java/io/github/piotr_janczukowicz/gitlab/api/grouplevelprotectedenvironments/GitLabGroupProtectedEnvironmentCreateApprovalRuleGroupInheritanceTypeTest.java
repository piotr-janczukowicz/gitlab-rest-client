package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupProtectedEnvironmentCreateApprovalRuleGroupInheritanceTypeTest
        extends AbstractClosedEnumTest<GitLabGroupProtectedEnvironmentCreateApprovalRuleGroupInheritanceType, Integer> {

    GitLabGroupProtectedEnvironmentCreateApprovalRuleGroupInheritanceTypeTest() {
        super(
                GitLabGroupProtectedEnvironmentCreateApprovalRuleGroupInheritanceType.class,
                GitLabGroupProtectedEnvironmentCreateApprovalRuleGroupInheritanceType::of,
                GitLabGroupProtectedEnvironmentCreateApprovalRuleGroupInheritanceType::value,
                -12_345);
    }
}
