package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabProjectProtectedEnvironmentCreateApprovalRuleGroupInheritanceTypeTest
        extends AbstractClosedEnumTest<
                GitLabProjectProtectedEnvironmentCreateApprovalRuleGroupInheritanceType, Integer> {

    GitLabProjectProtectedEnvironmentCreateApprovalRuleGroupInheritanceTypeTest() {
        super(
                GitLabProjectProtectedEnvironmentCreateApprovalRuleGroupInheritanceType.class,
                GitLabProjectProtectedEnvironmentCreateApprovalRuleGroupInheritanceType::of,
                GitLabProjectProtectedEnvironmentCreateApprovalRuleGroupInheritanceType::value,
                -12_345);
    }
}
