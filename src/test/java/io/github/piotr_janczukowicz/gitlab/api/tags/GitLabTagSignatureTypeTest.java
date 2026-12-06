package io.github.piotr_janczukowicz.gitlab.api.tags;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabTagSignatureTypeTest extends AbstractOpenStringEnumTest<GitLabTagSignatureType> {

    GitLabTagSignatureTypeTest() {
        super(
                GitLabTagSignatureType.class,
                GitLabTagSignatureType::of,
                GitLabTagSignatureType::value,
                "unknown-value",
                GitLabTagSignatureType.UNRECOGNIZED);
    }
}
