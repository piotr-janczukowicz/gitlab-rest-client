package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMobilePushSubscriptionContentKeyTest
        extends AbstractOpenStringEnumTest<GitLabMobilePushSubscriptionContentKey> {

    GitLabMobilePushSubscriptionContentKeyTest() {
        super(
                GitLabMobilePushSubscriptionContentKey.class,
                GitLabMobilePushSubscriptionContentKey::of,
                GitLabMobilePushSubscriptionContentKey::value,
                "unknown-value",
                GitLabMobilePushSubscriptionContentKey.UNRECOGNIZED);
    }
}
