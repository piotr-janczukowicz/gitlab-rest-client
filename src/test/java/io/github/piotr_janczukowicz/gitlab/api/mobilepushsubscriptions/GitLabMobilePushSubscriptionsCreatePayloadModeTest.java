package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMobilePushSubscriptionsCreatePayloadModeTest
        extends AbstractClosedStringEnumTest<GitLabMobilePushSubscriptionsCreatePayloadMode> {

    GitLabMobilePushSubscriptionsCreatePayloadModeTest() {
        super(
                GitLabMobilePushSubscriptionsCreatePayloadMode.class,
                GitLabMobilePushSubscriptionsCreatePayloadMode::of,
                GitLabMobilePushSubscriptionsCreatePayloadMode::value,
                "unknown-value");
    }
}
