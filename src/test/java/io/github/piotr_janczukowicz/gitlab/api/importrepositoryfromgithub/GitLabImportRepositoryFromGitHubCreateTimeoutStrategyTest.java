package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfromgithub;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabImportRepositoryFromGitHubCreateTimeoutStrategyTest
        extends AbstractClosedStringEnumTest<GitLabImportRepositoryFromGitHubCreateTimeoutStrategy> {

    GitLabImportRepositoryFromGitHubCreateTimeoutStrategyTest() {
        super(
                GitLabImportRepositoryFromGitHubCreateTimeoutStrategy.class,
                GitLabImportRepositoryFromGitHubCreateTimeoutStrategy::of,
                GitLabImportRepositoryFromGitHubCreateTimeoutStrategy::value,
                "unknown-value");
    }
}
