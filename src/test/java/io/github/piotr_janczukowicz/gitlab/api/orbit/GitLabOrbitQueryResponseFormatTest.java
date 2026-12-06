package io.github.piotr_janczukowicz.gitlab.api.orbit;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOrbitQueryResponseFormatTest extends AbstractClosedStringEnumTest<GitLabOrbitQueryResponseFormat> {

    GitLabOrbitQueryResponseFormatTest() {
        super(
                GitLabOrbitQueryResponseFormat.class,
                GitLabOrbitQueryResponseFormat::of,
                GitLabOrbitQueryResponseFormat::value,
                "unknown-value");
    }
}
