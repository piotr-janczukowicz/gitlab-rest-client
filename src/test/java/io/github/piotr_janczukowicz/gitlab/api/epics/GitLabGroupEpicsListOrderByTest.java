package io.github.piotr_janczukowicz.gitlab.api.epics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupEpicsListOrderByTest extends AbstractClosedStringEnumTest<GitLabGroupEpicsListOrderBy> {

    GitLabGroupEpicsListOrderByTest() {
        super(
                GitLabGroupEpicsListOrderBy.class,
                GitLabGroupEpicsListOrderBy::of,
                GitLabGroupEpicsListOrderBy::value,
                "unknown-value");
    }
}
