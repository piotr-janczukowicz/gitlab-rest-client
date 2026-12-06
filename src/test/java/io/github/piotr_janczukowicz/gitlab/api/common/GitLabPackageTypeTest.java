package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabPackageTypeTest extends AbstractOpenStringEnumTest<GitLabPackageType> {

    GitLabPackageTypeTest() {
        super(
                GitLabPackageType.class,
                GitLabPackageType::of,
                GitLabPackageType::value,
                "unknown-value",
                GitLabPackageType.UNRECOGNIZED);
    }
}
