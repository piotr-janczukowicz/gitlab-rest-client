package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabReleaseLinkTypeTest extends AbstractOpenStringEnumTest<GitLabReleaseLinkType> {

    GitLabReleaseLinkTypeTest() {
        super(
                GitLabReleaseLinkType.class,
                GitLabReleaseLinkType::of,
                GitLabReleaseLinkType::value,
                "unknown-value",
                GitLabReleaseLinkType.UNRECOGNIZED);
    }
}
