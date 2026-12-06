package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCommitDiscussionCreatePositionTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectCommitDiscussionCreatePositionType> {

    GitLabProjectCommitDiscussionCreatePositionTypeTest() {
        super(
                GitLabProjectCommitDiscussionCreatePositionType.class,
                GitLabProjectCommitDiscussionCreatePositionType::of,
                GitLabProjectCommitDiscussionCreatePositionType::value,
                "unknown-value");
    }
}
