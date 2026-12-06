package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabConanV2PackageFileCallFileNameTest
        extends AbstractClosedStringEnumTest<GitLabConanV2PackageFileCallFileName> {

    GitLabConanV2PackageFileCallFileNameTest() {
        super(
                GitLabConanV2PackageFileCallFileName.class,
                GitLabConanV2PackageFileCallFileName::of,
                GitLabConanV2PackageFileCallFileName::value,
                "unknown-value");
    }
}
