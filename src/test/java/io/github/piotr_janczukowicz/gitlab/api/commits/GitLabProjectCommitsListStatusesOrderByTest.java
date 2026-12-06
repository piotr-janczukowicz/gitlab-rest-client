package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCommitsListStatusesOrderByTest
        extends AbstractClosedStringEnumTest<GitLabProjectCommitsListStatusesOrderBy> {

    GitLabProjectCommitsListStatusesOrderByTest() {
        super(
                GitLabProjectCommitsListStatusesOrderBy.class,
                GitLabProjectCommitsListStatusesOrderBy::of,
                GitLabProjectCommitsListStatusesOrderBy::value,
                "unknown-value");
    }
}
