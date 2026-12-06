package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPackagesCallGenericDownloadModeTest
        extends AbstractClosedStringEnumTest<GitLabProjectPackagesCallGenericDownloadMode> {

    GitLabProjectPackagesCallGenericDownloadModeTest() {
        super(
                GitLabProjectPackagesCallGenericDownloadMode.class,
                GitLabProjectPackagesCallGenericDownloadMode::of,
                GitLabProjectPackagesCallGenericDownloadMode::value,
                "unknown-value");
    }
}
