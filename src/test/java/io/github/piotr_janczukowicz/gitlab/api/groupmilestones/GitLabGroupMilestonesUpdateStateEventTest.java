package io.github.piotr_janczukowicz.gitlab.api.groupmilestones;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupMilestonesUpdateStateEventTest
        extends AbstractClosedStringEnumTest<GitLabGroupMilestonesUpdateStateEvent> {

    GitLabGroupMilestonesUpdateStateEventTest() {
        super(
                GitLabGroupMilestonesUpdateStateEvent.class,
                GitLabGroupMilestonesUpdateStateEvent::of,
                GitLabGroupMilestonesUpdateStateEvent::value,
                "unknown-value");
    }
}
