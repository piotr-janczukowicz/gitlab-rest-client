package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListRunnersStatusTest extends AbstractClosedStringEnumTest<GitLabGroupListRunnersStatus> {

    GitLabGroupListRunnersStatusTest() {
        super(
                GitLabGroupListRunnersStatus.class,
                GitLabGroupListRunnersStatus::of,
                GitLabGroupListRunnersStatus::value,
                "unknown-value");
    }
}
