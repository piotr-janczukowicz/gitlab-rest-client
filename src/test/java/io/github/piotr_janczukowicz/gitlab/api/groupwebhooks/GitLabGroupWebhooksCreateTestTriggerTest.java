package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWebhooksCreateTestTriggerTest
        extends AbstractClosedStringEnumTest<GitLabGroupWebhooksCreateTestTrigger> {

    GitLabGroupWebhooksCreateTestTriggerTest() {
        super(
                GitLabGroupWebhooksCreateTestTrigger.class,
                GitLabGroupWebhooksCreateTestTrigger::of,
                GitLabGroupWebhooksCreateTestTrigger::value,
                "unknown-value");
    }
}
