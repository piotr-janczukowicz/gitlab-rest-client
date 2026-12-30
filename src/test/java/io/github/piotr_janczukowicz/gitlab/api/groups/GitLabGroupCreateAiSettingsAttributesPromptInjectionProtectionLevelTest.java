package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupCreateAiSettingsAttributesPromptInjectionProtectionLevelTest
        extends AbstractClosedStringEnumTest<GitLabGroupCreateAiSettingsAttributesPromptInjectionProtectionLevel> {

    GitLabGroupCreateAiSettingsAttributesPromptInjectionProtectionLevelTest() {
        super(
                GitLabGroupCreateAiSettingsAttributesPromptInjectionProtectionLevel.class,
                GitLabGroupCreateAiSettingsAttributesPromptInjectionProtectionLevel::of,
                GitLabGroupCreateAiSettingsAttributesPromptInjectionProtectionLevel::value,
                "unknown-value");
    }
}
