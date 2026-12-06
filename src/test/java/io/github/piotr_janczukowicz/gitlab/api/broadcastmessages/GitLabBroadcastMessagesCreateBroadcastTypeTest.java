package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabBroadcastMessagesCreateBroadcastTypeTest
        extends AbstractClosedStringEnumTest<GitLabBroadcastMessagesCreateBroadcastType> {

    GitLabBroadcastMessagesCreateBroadcastTypeTest() {
        super(
                GitLabBroadcastMessagesCreateBroadcastType.class,
                GitLabBroadcastMessagesCreateBroadcastType::of,
                GitLabBroadcastMessagesCreateBroadcastType::value,
                "unknown-value");
    }
}
