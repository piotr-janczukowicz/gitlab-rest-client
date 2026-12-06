package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWebhooksUpdateBranchFilterStrategyTest
        extends AbstractClosedStringEnumTest<GitLabGroupWebhooksUpdateBranchFilterStrategy> {

    GitLabGroupWebhooksUpdateBranchFilterStrategyTest() {
        super(
                GitLabGroupWebhooksUpdateBranchFilterStrategy.class,
                GitLabGroupWebhooksUpdateBranchFilterStrategy::of,
                GitLabGroupWebhooksUpdateBranchFilterStrategy::value,
                "unknown-value");
    }
}
