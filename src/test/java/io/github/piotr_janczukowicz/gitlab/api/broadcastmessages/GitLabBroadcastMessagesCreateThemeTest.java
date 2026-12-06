package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabBroadcastMessagesCreateThemeTest extends AbstractClosedStringEnumTest<GitLabBroadcastMessagesCreateTheme> {

    GitLabBroadcastMessagesCreateThemeTest() {
        super(
                GitLabBroadcastMessagesCreateTheme.class,
                GitLabBroadcastMessagesCreateTheme::of,
                GitLabBroadcastMessagesCreateTheme::value,
                "unknown-value");
    }
}
