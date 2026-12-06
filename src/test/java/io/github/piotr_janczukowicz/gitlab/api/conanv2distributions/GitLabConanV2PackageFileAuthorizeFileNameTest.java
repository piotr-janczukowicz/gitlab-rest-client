package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabConanV2PackageFileAuthorizeFileNameTest
        extends AbstractClosedStringEnumTest<GitLabConanV2PackageFileAuthorizeFileName> {

    GitLabConanV2PackageFileAuthorizeFileNameTest() {
        super(
                GitLabConanV2PackageFileAuthorizeFileName.class,
                GitLabConanV2PackageFileAuthorizeFileName::of,
                GitLabConanV2PackageFileAuthorizeFileName::value,
                "unknown-value");
    }
}
