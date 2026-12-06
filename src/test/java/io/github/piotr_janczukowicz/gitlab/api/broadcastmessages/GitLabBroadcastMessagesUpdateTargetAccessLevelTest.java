package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabBroadcastMessagesUpdateTargetAccessLevelTest
        extends AbstractClosedEnumTest<GitLabBroadcastMessagesUpdateTargetAccessLevel, Integer> {

    GitLabBroadcastMessagesUpdateTargetAccessLevelTest() {
        super(
                GitLabBroadcastMessagesUpdateTargetAccessLevel.class,
                GitLabBroadcastMessagesUpdateTargetAccessLevel::of,
                GitLabBroadcastMessagesUpdateTargetAccessLevel::value,
                -12_345);
    }
}
