package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateApprovalRuleReportTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateApprovalRuleReportType> {

    GitLabProjectCreateApprovalRuleReportTypeTest() {
        super(
                GitLabProjectCreateApprovalRuleReportType.class,
                GitLabProjectCreateApprovalRuleReportType::of,
                GitLabProjectCreateApprovalRuleReportType::value,
                "unknown-value");
    }
}
