package io.github.piotr_janczukowicz.gitlab.api.orbit;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOrbitCreateQueryResponseFormatTest
        extends AbstractClosedStringEnumTest<GitLabOrbitCreateQueryResponseFormat> {

    GitLabOrbitCreateQueryResponseFormatTest() {
        super(
                GitLabOrbitCreateQueryResponseFormat.class,
                GitLabOrbitCreateQueryResponseFormat::of,
                GitLabOrbitCreateQueryResponseFormat::value,
                "unknown-value");
    }
}
