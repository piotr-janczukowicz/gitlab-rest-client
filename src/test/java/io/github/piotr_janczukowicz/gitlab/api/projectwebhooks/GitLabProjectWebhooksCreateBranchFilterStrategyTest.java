package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWebhooksCreateBranchFilterStrategyTest
        extends AbstractClosedStringEnumTest<GitLabProjectWebhooksCreateBranchFilterStrategy> {

    GitLabProjectWebhooksCreateBranchFilterStrategyTest() {
        super(
                GitLabProjectWebhooksCreateBranchFilterStrategy.class,
                GitLabProjectWebhooksCreateBranchFilterStrategy::of,
                GitLabProjectWebhooksCreateBranchFilterStrategy::value,
                "unknown-value");
    }
}
