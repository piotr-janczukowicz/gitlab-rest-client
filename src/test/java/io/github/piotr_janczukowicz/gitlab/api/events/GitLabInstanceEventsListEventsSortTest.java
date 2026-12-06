package io.github.piotr_janczukowicz.gitlab.api.events;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceEventsListEventsSortTest extends AbstractClosedStringEnumTest<GitLabInstanceEventsListEventsSort> {

    GitLabInstanceEventsListEventsSortTest() {
        super(
                GitLabInstanceEventsListEventsSort.class,
                GitLabInstanceEventsListEventsSort::of,
                GitLabInstanceEventsListEventsSort::value,
                "unknown-value");
    }
}
