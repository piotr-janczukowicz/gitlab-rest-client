package io.github.piotr_janczukowicz.gitlab.api.vscode;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabVsCodeGetV1ResourceNameTest extends AbstractClosedStringEnumTest<GitLabVsCodeGetV1ResourceName> {

    GitLabVsCodeGetV1ResourceNameTest() {
        super(
                GitLabVsCodeGetV1ResourceName.class,
                GitLabVsCodeGetV1ResourceName::of,
                GitLabVsCodeGetV1ResourceName::value,
                "unknown-value");
    }
}
