package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateSecurityAndComplianceAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateSecurityAndComplianceAccessLevel> {

    GitLabProjectCreateSecurityAndComplianceAccessLevelTest() {
        super(
                GitLabProjectCreateSecurityAndComplianceAccessLevel.class,
                GitLabProjectCreateSecurityAndComplianceAccessLevel::of,
                GitLabProjectCreateSecurityAndComplianceAccessLevel::value,
                "unknown-value");
    }
}
