package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceRunnersListAllStatusTest extends AbstractClosedStringEnumTest<GitLabInstanceRunnersListAllStatus> {

    GitLabInstanceRunnersListAllStatusTest() {
        super(
                GitLabInstanceRunnersListAllStatus.class,
                GitLabInstanceRunnersListAllStatus::of,
                GitLabInstanceRunnersListAllStatus::value,
                "unknown-value");
    }
}
