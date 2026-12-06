package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPackagesGetPackageFilesDownloadModeTest
        extends AbstractClosedStringEnumTest<GitLabProjectPackagesGetPackageFilesDownloadMode> {

    GitLabProjectPackagesGetPackageFilesDownloadModeTest() {
        super(
                GitLabProjectPackagesGetPackageFilesDownloadMode.class,
                GitLabProjectPackagesGetPackageFilesDownloadMode::of,
                GitLabProjectPackagesGetPackageFilesDownloadMode::value,
                "unknown-value");
    }
}
