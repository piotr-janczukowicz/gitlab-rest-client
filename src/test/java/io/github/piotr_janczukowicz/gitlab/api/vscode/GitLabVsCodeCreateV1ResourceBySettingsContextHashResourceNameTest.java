package io.github.piotr_janczukowicz.gitlab.api.vscode;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabVsCodeCreateV1ResourceBySettingsContextHashResourceNameTest
        extends AbstractClosedStringEnumTest<GitLabVsCodeCreateV1ResourceBySettingsContextHashResourceName> {

    GitLabVsCodeCreateV1ResourceBySettingsContextHashResourceNameTest() {
        super(
                GitLabVsCodeCreateV1ResourceBySettingsContextHashResourceName.class,
                GitLabVsCodeCreateV1ResourceBySettingsContextHashResourceName::of,
                GitLabVsCodeCreateV1ResourceBySettingsContextHashResourceName::value,
                "unknown-value");
    }
}
