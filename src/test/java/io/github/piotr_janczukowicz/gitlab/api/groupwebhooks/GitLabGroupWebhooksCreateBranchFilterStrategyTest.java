package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWebhooksCreateBranchFilterStrategyTest
        extends AbstractClosedStringEnumTest<GitLabGroupWebhooksCreateBranchFilterStrategy> {

    GitLabGroupWebhooksCreateBranchFilterStrategyTest() {
        super(
                GitLabGroupWebhooksCreateBranchFilterStrategy.class,
                GitLabGroupWebhooksCreateBranchFilterStrategy::of,
                GitLabGroupWebhooksCreateBranchFilterStrategy::value,
                "unknown-value");
    }
}
