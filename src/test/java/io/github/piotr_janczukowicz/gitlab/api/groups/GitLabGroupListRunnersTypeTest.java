package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListRunnersTypeTest extends AbstractClosedStringEnumTest<GitLabGroupListRunnersType> {

    GitLabGroupListRunnersTypeTest() {
        super(
                GitLabGroupListRunnersType.class,
                GitLabGroupListRunnersType::of,
                GitLabGroupListRunnersType::value,
                "unknown-value");
    }
}
