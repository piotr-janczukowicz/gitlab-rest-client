package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserDuoCodeReviewDefaultLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserDuoCodeReviewDefaultLevel> {

    GitLabProjectCreateUserDuoCodeReviewDefaultLevelTest() {
        super(
                GitLabProjectCreateUserDuoCodeReviewDefaultLevel.class,
                GitLabProjectCreateUserDuoCodeReviewDefaultLevel::of,
                GitLabProjectCreateUserDuoCodeReviewDefaultLevel::value,
                "unknown-value");
    }
}
