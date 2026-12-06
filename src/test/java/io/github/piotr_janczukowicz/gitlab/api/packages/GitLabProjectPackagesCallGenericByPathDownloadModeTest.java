package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPackagesCallGenericByPathDownloadModeTest
        extends AbstractClosedStringEnumTest<GitLabProjectPackagesCallGenericByPathDownloadMode> {

    GitLabProjectPackagesCallGenericByPathDownloadModeTest() {
        super(
                GitLabProjectPackagesCallGenericByPathDownloadMode.class,
                GitLabProjectPackagesCallGenericByPathDownloadMode::of,
                GitLabProjectPackagesCallGenericByPathDownloadMode::value,
                "unknown-value");
    }
}
