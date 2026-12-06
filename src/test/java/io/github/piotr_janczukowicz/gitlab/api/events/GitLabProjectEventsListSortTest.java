package io.github.piotr_janczukowicz.gitlab.api.events;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectEventsListSortTest extends AbstractClosedStringEnumTest<GitLabProjectEventsListSort> {

    GitLabProjectEventsListSortTest() {
        super(
                GitLabProjectEventsListSort.class,
                GitLabProjectEventsListSort::of,
                GitLabProjectEventsListSort::value,
                "unknown-value");
    }
}
