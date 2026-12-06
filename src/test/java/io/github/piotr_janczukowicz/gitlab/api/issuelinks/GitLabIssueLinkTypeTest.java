package io.github.piotr_janczukowicz.gitlab.api.issuelinks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabIssueLinkTypeTest extends AbstractOpenStringEnumTest<GitLabIssueLinkType> {

    GitLabIssueLinkTypeTest() {
        super(
                GitLabIssueLinkType.class,
                GitLabIssueLinkType::of,
                GitLabIssueLinkType::value,
                "unknown-value",
                GitLabIssueLinkType.UNRECOGNIZED);
    }
}
