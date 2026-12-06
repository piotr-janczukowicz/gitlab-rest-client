package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListPackagesStatusTest extends AbstractClosedStringEnumTest<GitLabGroupListPackagesStatus> {

    GitLabGroupListPackagesStatusTest() {
        super(
                GitLabGroupListPackagesStatus.class,
                GitLabGroupListPackagesStatus::of,
                GitLabGroupListPackagesStatus::value,
                "unknown-value");
    }
}
