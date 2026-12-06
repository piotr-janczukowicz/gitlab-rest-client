package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectRunnersListStatusTest extends AbstractClosedStringEnumTest<GitLabProjectRunnersListStatus> {

    GitLabProjectRunnersListStatusTest() {
        super(
                GitLabProjectRunnersListStatus.class,
                GitLabProjectRunnersListStatus::of,
                GitLabProjectRunnersListStatus::value,
                "unknown-value");
    }
}
