package io.github.piotr_janczukowicz.gitlab.api.projectmilestones;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectMilestonesUpdateStateEventTest
        extends AbstractClosedStringEnumTest<GitLabProjectMilestonesUpdateStateEvent> {

    GitLabProjectMilestonesUpdateStateEventTest() {
        super(
                GitLabProjectMilestonesUpdateStateEvent.class,
                GitLabProjectMilestonesUpdateStateEvent::of,
                GitLabProjectMilestonesUpdateStateEvent::value,
                "unknown-value");
    }
}
