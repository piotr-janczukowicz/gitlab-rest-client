package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMobilePushSubscriptionsCreatePlatformTest
        extends AbstractClosedStringEnumTest<GitLabMobilePushSubscriptionsCreatePlatform> {

    GitLabMobilePushSubscriptionsCreatePlatformTest() {
        super(
                GitLabMobilePushSubscriptionsCreatePlatform.class,
                GitLabMobilePushSubscriptionsCreatePlatform::of,
                GitLabMobilePushSubscriptionsCreatePlatform::value,
                "unknown-value");
    }
}
