package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabResourceAccessTokenWithTokenResourceTypeTest
        extends AbstractOpenStringEnumTest<GitLabResourceAccessTokenWithTokenResourceType> {

    GitLabResourceAccessTokenWithTokenResourceTypeTest() {
        super(
                GitLabResourceAccessTokenWithTokenResourceType.class,
                GitLabResourceAccessTokenWithTokenResourceType::of,
                GitLabResourceAccessTokenWithTokenResourceType::value,
                "unknown-value",
                GitLabResourceAccessTokenWithTokenResourceType.UNRECOGNIZED);
    }
}
