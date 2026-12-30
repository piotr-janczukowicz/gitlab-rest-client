package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserSecurityAndComplianceAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserSecurityAndComplianceAccessLevel> {

    GitLabProjectCreateUserSecurityAndComplianceAccessLevelTest() {
        super(
                GitLabProjectCreateUserSecurityAndComplianceAccessLevel.class,
                GitLabProjectCreateUserSecurityAndComplianceAccessLevel::of,
                GitLabProjectCreateUserSecurityAndComplianceAccessLevel::value,
                "unknown-value");
    }
}
