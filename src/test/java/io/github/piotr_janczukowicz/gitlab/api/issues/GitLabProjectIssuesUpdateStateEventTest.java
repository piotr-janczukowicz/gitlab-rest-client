package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIssuesUpdateStateEventTest
        extends AbstractClosedStringEnumTest<GitLabProjectIssuesUpdateStateEvent> {

    GitLabProjectIssuesUpdateStateEventTest() {
        super(
                GitLabProjectIssuesUpdateStateEvent.class,
                GitLabProjectIssuesUpdateStateEvent::of,
                GitLabProjectIssuesUpdateStateEvent::value,
                "unknown-value");
    }
}
