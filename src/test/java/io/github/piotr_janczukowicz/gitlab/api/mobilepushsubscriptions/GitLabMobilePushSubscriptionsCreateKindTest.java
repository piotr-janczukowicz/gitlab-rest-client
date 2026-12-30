package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMobilePushSubscriptionsCreateKindTest
        extends AbstractClosedStringEnumTest<GitLabMobilePushSubscriptionsCreateKind> {

    GitLabMobilePushSubscriptionsCreateKindTest() {
        super(
                GitLabMobilePushSubscriptionsCreateKind.class,
                GitLabMobilePushSubscriptionsCreateKind::of,
                GitLabMobilePushSubscriptionsCreateKind::value,
                "unknown-value");
    }
}
