package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceRunnersListStatusTest extends AbstractClosedStringEnumTest<GitLabInstanceRunnersListStatus> {

    GitLabInstanceRunnersListStatusTest() {
        super(
                GitLabInstanceRunnersListStatus.class,
                GitLabInstanceRunnersListStatus::of,
                GitLabInstanceRunnersListStatus::value,
                "unknown-value");
    }
}
