package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabProjectProtectedEnvironmentUpdateApprovalRuleGroupInheritanceTypeTest
        extends AbstractClosedEnumTest<
                GitLabProjectProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType, Integer> {

    GitLabProjectProtectedEnvironmentUpdateApprovalRuleGroupInheritanceTypeTest() {
        super(
                GitLabProjectProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType.class,
                GitLabProjectProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType::of,
                GitLabProjectProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType::value,
                -12_345);
    }
}
