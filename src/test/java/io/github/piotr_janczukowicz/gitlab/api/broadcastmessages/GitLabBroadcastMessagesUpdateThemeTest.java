package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabBroadcastMessagesUpdateThemeTest extends AbstractClosedStringEnumTest<GitLabBroadcastMessagesUpdateTheme> {

    GitLabBroadcastMessagesUpdateThemeTest() {
        super(
                GitLabBroadcastMessagesUpdateTheme.class,
                GitLabBroadcastMessagesUpdateTheme::of,
                GitLabBroadcastMessagesUpdateTheme::value,
                "unknown-value");
    }
}
