package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateSecurityAndComplianceAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateSecurityAndComplianceAccessLevel> {

    GitLabProjectUpdateSecurityAndComplianceAccessLevelTest() {
        super(
                GitLabProjectUpdateSecurityAndComplianceAccessLevel.class,
                GitLabProjectUpdateSecurityAndComplianceAccessLevel::of,
                GitLabProjectUpdateSecurityAndComplianceAccessLevel::value,
                "unknown-value");
    }
}
