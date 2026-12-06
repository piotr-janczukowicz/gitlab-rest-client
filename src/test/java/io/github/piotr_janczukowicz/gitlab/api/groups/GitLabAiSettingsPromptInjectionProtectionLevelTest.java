package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiSettingsPromptInjectionProtectionLevelTest
        extends AbstractOpenStringEnumTest<GitLabAiSettingsPromptInjectionProtectionLevel> {

    GitLabAiSettingsPromptInjectionProtectionLevelTest() {
        super(
                GitLabAiSettingsPromptInjectionProtectionLevel.class,
                GitLabAiSettingsPromptInjectionProtectionLevel::of,
                GitLabAiSettingsPromptInjectionProtectionLevel::value,
                "unknown-value",
                GitLabAiSettingsPromptInjectionProtectionLevel.UNRECOGNIZED);
    }
}
