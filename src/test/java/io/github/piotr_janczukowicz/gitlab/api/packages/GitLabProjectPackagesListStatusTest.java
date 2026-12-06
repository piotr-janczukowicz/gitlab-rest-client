package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPackagesListStatusTest extends AbstractClosedStringEnumTest<GitLabProjectPackagesListStatus> {

    GitLabProjectPackagesListStatusTest() {
        super(
                GitLabProjectPackagesListStatus.class,
                GitLabProjectPackagesListStatus::of,
                GitLabProjectPackagesListStatus::value,
                "unknown-value");
    }
}
