package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWebhooksListEventsStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectWebhooksListEventsStatus> {

    GitLabProjectWebhooksListEventsStatusTest() {
        super(
                GitLabProjectWebhooksListEventsStatus.class,
                GitLabProjectWebhooksListEventsStatus::of,
                GitLabProjectWebhooksListEventsStatus::value,
                "unknown-value");
    }
}
