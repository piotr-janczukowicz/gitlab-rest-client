package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfrombitbucketserver;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabImportRepositoryFromBitbucketServerCreateTimeoutStrategyTest
        extends AbstractClosedStringEnumTest<GitLabImportRepositoryFromBitbucketServerCreateTimeoutStrategy> {

    GitLabImportRepositoryFromBitbucketServerCreateTimeoutStrategyTest() {
        super(
                GitLabImportRepositoryFromBitbucketServerCreateTimeoutStrategy.class,
                GitLabImportRepositoryFromBitbucketServerCreateTimeoutStrategy::of,
                GitLabImportRepositoryFromBitbucketServerCreateTimeoutStrategy::value,
                "unknown-value");
    }
}
