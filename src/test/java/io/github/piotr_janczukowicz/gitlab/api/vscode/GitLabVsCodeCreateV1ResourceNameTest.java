package io.github.piotr_janczukowicz.gitlab.api.vscode;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabVsCodeCreateV1ResourceNameTest extends AbstractClosedStringEnumTest<GitLabVsCodeCreateV1ResourceName> {

    GitLabVsCodeCreateV1ResourceNameTest() {
        super(
                GitLabVsCodeCreateV1ResourceName.class,
                GitLabVsCodeCreateV1ResourceName::of,
                GitLabVsCodeCreateV1ResourceName::value,
                "unknown-value");
    }
}
