package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsUpdateWorkItemStateEventTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsUpdateWorkItemStateEvent> {

    GitLabGroupWorkItemsUpdateWorkItemStateEventTest() {
        super(
                GitLabGroupWorkItemsUpdateWorkItemStateEvent.class,
                GitLabGroupWorkItemsUpdateWorkItemStateEvent::of,
                GitLabGroupWorkItemsUpdateWorkItemStateEvent::value,
                "unknown-value");
    }
}
