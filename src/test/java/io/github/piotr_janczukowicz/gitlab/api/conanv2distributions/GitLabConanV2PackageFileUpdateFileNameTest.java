package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabConanV2PackageFileUpdateFileNameTest
        extends AbstractClosedStringEnumTest<GitLabConanV2PackageFileUpdateFileName> {

    GitLabConanV2PackageFileUpdateFileNameTest() {
        super(
                GitLabConanV2PackageFileUpdateFileName.class,
                GitLabConanV2PackageFileUpdateFileName::of,
                GitLabConanV2PackageFileUpdateFileName::value,
                "unknown-value");
    }
}
