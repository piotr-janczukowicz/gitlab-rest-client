package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupUpdateAiSettingsAttributesPromptInjectionProtectionLevelTest
        extends AbstractClosedStringEnumTest<GitLabGroupUpdateAiSettingsAttributesPromptInjectionProtectionLevel> {

    GitLabGroupUpdateAiSettingsAttributesPromptInjectionProtectionLevelTest() {
        super(
                GitLabGroupUpdateAiSettingsAttributesPromptInjectionProtectionLevel.class,
                GitLabGroupUpdateAiSettingsAttributesPromptInjectionProtectionLevel::of,
                GitLabGroupUpdateAiSettingsAttributesPromptInjectionProtectionLevel::value,
                "unknown-value");
    }
}
