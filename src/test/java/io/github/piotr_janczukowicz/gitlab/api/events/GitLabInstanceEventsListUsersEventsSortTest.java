package io.github.piotr_janczukowicz.gitlab.api.events;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceEventsListUsersEventsSortTest
        extends AbstractClosedStringEnumTest<GitLabInstanceEventsListUsersEventsSort> {

    GitLabInstanceEventsListUsersEventsSortTest() {
        super(
                GitLabInstanceEventsListUsersEventsSort.class,
                GitLabInstanceEventsListUsersEventsSort::of,
                GitLabInstanceEventsListUsersEventsSort::value,
                "unknown-value");
    }
}
