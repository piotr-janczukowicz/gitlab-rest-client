package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabResourceAccessTokenResourceTypeTest
        extends AbstractOpenStringEnumTest<GitLabResourceAccessTokenResourceType> {

    GitLabResourceAccessTokenResourceTypeTest() {
        super(
                GitLabResourceAccessTokenResourceType.class,
                GitLabResourceAccessTokenResourceType::of,
                GitLabResourceAccessTokenResourceType::value,
                "unknown-value",
                GitLabResourceAccessTokenResourceType.UNRECOGNIZED);
    }
}
