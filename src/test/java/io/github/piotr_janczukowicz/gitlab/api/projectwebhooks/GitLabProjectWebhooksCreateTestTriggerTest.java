package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWebhooksCreateTestTriggerTest
        extends AbstractClosedStringEnumTest<GitLabProjectWebhooksCreateTestTrigger> {

    GitLabProjectWebhooksCreateTestTriggerTest() {
        super(
                GitLabProjectWebhooksCreateTestTrigger.class,
                GitLabProjectWebhooksCreateTestTrigger::of,
                GitLabProjectWebhooksCreateTestTrigger::value,
                "unknown-value");
    }
}
