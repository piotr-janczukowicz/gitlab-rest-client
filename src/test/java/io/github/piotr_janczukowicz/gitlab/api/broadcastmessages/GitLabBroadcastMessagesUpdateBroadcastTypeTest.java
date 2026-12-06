package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabBroadcastMessagesUpdateBroadcastTypeTest
        extends AbstractClosedStringEnumTest<GitLabBroadcastMessagesUpdateBroadcastType> {

    GitLabBroadcastMessagesUpdateBroadcastTypeTest() {
        super(
                GitLabBroadcastMessagesUpdateBroadcastType.class,
                GitLabBroadcastMessagesUpdateBroadcastType::of,
                GitLabBroadcastMessagesUpdateBroadcastType::value,
                "unknown-value");
    }
}
