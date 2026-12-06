package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectRunnersListTypeTest extends AbstractClosedStringEnumTest<GitLabProjectRunnersListType> {

    GitLabProjectRunnersListTypeTest() {
        super(
                GitLabProjectRunnersListType.class,
                GitLabProjectRunnersListType::of,
                GitLabProjectRunnersListType::value,
                "unknown-value");
    }
}
