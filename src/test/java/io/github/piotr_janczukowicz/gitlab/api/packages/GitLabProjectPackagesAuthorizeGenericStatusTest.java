package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPackagesAuthorizeGenericStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectPackagesAuthorizeGenericStatus> {

    GitLabProjectPackagesAuthorizeGenericStatusTest() {
        super(
                GitLabProjectPackagesAuthorizeGenericStatus.class,
                GitLabProjectPackagesAuthorizeGenericStatus::of,
                GitLabProjectPackagesAuthorizeGenericStatus::value,
                "unknown-value");
    }
}
