package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWebhooksListEventsStatusTest
        extends AbstractClosedStringEnumTest<GitLabGroupWebhooksListEventsStatus> {

    GitLabGroupWebhooksListEventsStatusTest() {
        super(
                GitLabGroupWebhooksListEventsStatus.class,
                GitLabGroupWebhooksListEventsStatus::of,
                GitLabGroupWebhooksListEventsStatus::value,
                "unknown-value");
    }
}
