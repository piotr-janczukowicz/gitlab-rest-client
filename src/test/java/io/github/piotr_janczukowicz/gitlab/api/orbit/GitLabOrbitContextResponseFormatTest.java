package io.github.piotr_janczukowicz.gitlab.api.orbit;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOrbitContextResponseFormatTest extends AbstractClosedStringEnumTest<GitLabOrbitContextResponseFormat> {

    GitLabOrbitContextResponseFormatTest() {
        super(
                GitLabOrbitContextResponseFormat.class,
                GitLabOrbitContextResponseFormat::of,
                GitLabOrbitContextResponseFormat::value,
                "unknown-value");
    }
}
