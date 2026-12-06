package io.github.piotr_janczukowicz.gitlab.api.epics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupEpicsListDashedOrderByTest extends AbstractClosedStringEnumTest<GitLabGroupEpicsListDashedOrderBy> {

    GitLabGroupEpicsListDashedOrderByTest() {
        super(
                GitLabGroupEpicsListDashedOrderBy.class,
                GitLabGroupEpicsListDashedOrderBy::of,
                GitLabGroupEpicsListDashedOrderBy::value,
                "unknown-value");
    }
}
