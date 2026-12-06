package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateApprovalSettingsRuleReportTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateApprovalSettingsRuleReportType> {

    GitLabProjectCreateApprovalSettingsRuleReportTypeTest() {
        super(
                GitLabProjectCreateApprovalSettingsRuleReportType.class,
                GitLabProjectCreateApprovalSettingsRuleReportType::of,
                GitLabProjectCreateApprovalSettingsRuleReportType::value,
                "unknown-value");
    }
}
