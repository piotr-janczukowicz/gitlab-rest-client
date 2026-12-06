package io.github.piotr_janczukowicz.gitlab.api.epics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupEpicsUpdateStateEventTest extends AbstractClosedStringEnumTest<GitLabGroupEpicsUpdateStateEvent> {

    GitLabGroupEpicsUpdateStateEventTest() {
        super(
                GitLabGroupEpicsUpdateStateEvent.class,
                GitLabGroupEpicsUpdateStateEvent::of,
                GitLabGroupEpicsUpdateStateEvent::value,
                "unknown-value");
    }
}
