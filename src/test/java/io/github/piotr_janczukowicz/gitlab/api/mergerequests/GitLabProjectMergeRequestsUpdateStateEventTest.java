package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectMergeRequestsUpdateStateEventTest
        extends AbstractClosedStringEnumTest<GitLabProjectMergeRequestsUpdateStateEvent> {

    GitLabProjectMergeRequestsUpdateStateEventTest() {
        super(
                GitLabProjectMergeRequestsUpdateStateEvent.class,
                GitLabProjectMergeRequestsUpdateStateEvent::of,
                GitLabProjectMergeRequestsUpdateStateEvent::value,
                "unknown-value");
    }
}
