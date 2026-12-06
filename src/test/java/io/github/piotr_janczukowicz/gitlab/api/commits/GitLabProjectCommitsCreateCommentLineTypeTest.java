package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCommitsCreateCommentLineTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectCommitsCreateCommentLineType> {

    GitLabProjectCommitsCreateCommentLineTypeTest() {
        super(
                GitLabProjectCommitsCreateCommentLineType.class,
                GitLabProjectCommitsCreateCommentLineType::of,
                GitLabProjectCommitsCreateCommentLineType::value,
                "unknown-value");
    }
}
