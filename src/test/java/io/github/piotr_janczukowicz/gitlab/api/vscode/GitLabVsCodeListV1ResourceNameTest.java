package io.github.piotr_janczukowicz.gitlab.api.vscode;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabVsCodeListV1ResourceNameTest extends AbstractClosedStringEnumTest<GitLabVsCodeListV1ResourceName> {

    GitLabVsCodeListV1ResourceNameTest() {
        super(
                GitLabVsCodeListV1ResourceName.class,
                GitLabVsCodeListV1ResourceName::of,
                GitLabVsCodeListV1ResourceName::value,
                "unknown-value");
    }
}
