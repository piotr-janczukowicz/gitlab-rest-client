package io.github.piotr_janczukowicz.gitlab.api.vscode;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabVsCodeGetV1ResourceBySettingsContextHashResourceNameTest
        extends AbstractClosedStringEnumTest<GitLabVsCodeGetV1ResourceBySettingsContextHashResourceName> {

    GitLabVsCodeGetV1ResourceBySettingsContextHashResourceNameTest() {
        super(
                GitLabVsCodeGetV1ResourceBySettingsContextHashResourceName.class,
                GitLabVsCodeGetV1ResourceBySettingsContextHashResourceName::of,
                GitLabVsCodeGetV1ResourceBySettingsContextHashResourceName::value,
                "unknown-value");
    }
}
