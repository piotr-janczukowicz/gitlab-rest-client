package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWebhooksUpdateBranchFilterStrategyTest
        extends AbstractClosedStringEnumTest<GitLabProjectWebhooksUpdateBranchFilterStrategy> {

    GitLabProjectWebhooksUpdateBranchFilterStrategyTest() {
        super(
                GitLabProjectWebhooksUpdateBranchFilterStrategy.class,
                GitLabProjectWebhooksUpdateBranchFilterStrategy::of,
                GitLabProjectWebhooksUpdateBranchFilterStrategy::value,
                "unknown-value");
    }
}
