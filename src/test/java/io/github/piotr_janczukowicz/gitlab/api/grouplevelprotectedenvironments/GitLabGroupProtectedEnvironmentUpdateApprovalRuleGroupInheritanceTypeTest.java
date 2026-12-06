package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupProtectedEnvironmentUpdateApprovalRuleGroupInheritanceTypeTest
        extends AbstractClosedEnumTest<GitLabGroupProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType, Integer> {

    GitLabGroupProtectedEnvironmentUpdateApprovalRuleGroupInheritanceTypeTest() {
        super(
                GitLabGroupProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType.class,
                GitLabGroupProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType::of,
                GitLabGroupProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType::value,
                -12_345);
    }
}
