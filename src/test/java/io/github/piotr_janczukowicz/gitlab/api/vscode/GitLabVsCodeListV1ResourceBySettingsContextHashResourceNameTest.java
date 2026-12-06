package io.github.piotr_janczukowicz.gitlab.api.vscode;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabVsCodeListV1ResourceBySettingsContextHashResourceNameTest
        extends AbstractClosedStringEnumTest<GitLabVsCodeListV1ResourceBySettingsContextHashResourceName> {

    GitLabVsCodeListV1ResourceBySettingsContextHashResourceNameTest() {
        super(
                GitLabVsCodeListV1ResourceBySettingsContextHashResourceName.class,
                GitLabVsCodeListV1ResourceBySettingsContextHashResourceName::of,
                GitLabVsCodeListV1ResourceBySettingsContextHashResourceName::value,
                "unknown-value");
    }
}
