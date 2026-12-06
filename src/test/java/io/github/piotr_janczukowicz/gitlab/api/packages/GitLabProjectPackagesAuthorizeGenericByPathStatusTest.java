package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPackagesAuthorizeGenericByPathStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectPackagesAuthorizeGenericByPathStatus> {

    GitLabProjectPackagesAuthorizeGenericByPathStatusTest() {
        super(
                GitLabProjectPackagesAuthorizeGenericByPathStatus.class,
                GitLabProjectPackagesAuthorizeGenericByPathStatus::of,
                GitLabProjectPackagesAuthorizeGenericByPathStatus::value,
                "unknown-value");
    }
}
