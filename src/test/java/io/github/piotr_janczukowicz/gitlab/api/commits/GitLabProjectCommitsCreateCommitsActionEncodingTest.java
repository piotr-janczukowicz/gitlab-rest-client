package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCommitsCreateCommitsActionEncodingTest
        extends AbstractClosedStringEnumTest<GitLabProjectCommitsCreateCommitsActionEncoding> {

    GitLabProjectCommitsCreateCommitsActionEncodingTest() {
        super(
                GitLabProjectCommitsCreateCommitsActionEncoding.class,
                GitLabProjectCommitsCreateCommitsActionEncoding::of,
                GitLabProjectCommitsCreateCommitsActionEncoding::value,
                "unknown-value");
    }
}
