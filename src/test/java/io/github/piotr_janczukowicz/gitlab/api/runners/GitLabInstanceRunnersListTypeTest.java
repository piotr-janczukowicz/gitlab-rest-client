package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceRunnersListTypeTest extends AbstractClosedStringEnumTest<GitLabInstanceRunnersListType> {

    GitLabInstanceRunnersListTypeTest() {
        super(
                GitLabInstanceRunnersListType.class,
                GitLabInstanceRunnersListType::of,
                GitLabInstanceRunnersListType::value,
                "unknown-value");
    }
}
