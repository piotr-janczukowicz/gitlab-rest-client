package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabBroadcastMessagesCreateTargetAccessLevelTest
        extends AbstractClosedEnumTest<GitLabBroadcastMessagesCreateTargetAccessLevel, Integer> {

    GitLabBroadcastMessagesCreateTargetAccessLevelTest() {
        super(
                GitLabBroadcastMessagesCreateTargetAccessLevel.class,
                GitLabBroadcastMessagesCreateTargetAccessLevel::of,
                GitLabBroadcastMessagesCreateTargetAccessLevel::value,
                -12_345);
    }
}
