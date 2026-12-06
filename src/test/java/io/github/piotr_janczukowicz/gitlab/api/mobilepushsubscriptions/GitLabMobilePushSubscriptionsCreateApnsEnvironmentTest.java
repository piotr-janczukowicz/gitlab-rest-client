package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMobilePushSubscriptionsCreateApnsEnvironmentTest
        extends AbstractClosedStringEnumTest<GitLabMobilePushSubscriptionsCreateApnsEnvironment> {

    GitLabMobilePushSubscriptionsCreateApnsEnvironmentTest() {
        super(
                GitLabMobilePushSubscriptionsCreateApnsEnvironment.class,
                GitLabMobilePushSubscriptionsCreateApnsEnvironment::of,
                GitLabMobilePushSubscriptionsCreateApnsEnvironment::value,
                "unknown-value");
    }
}
