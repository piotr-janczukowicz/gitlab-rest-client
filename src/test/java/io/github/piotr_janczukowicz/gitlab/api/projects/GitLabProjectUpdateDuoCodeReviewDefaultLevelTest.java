package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateDuoCodeReviewDefaultLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateDuoCodeReviewDefaultLevel> {

    GitLabProjectUpdateDuoCodeReviewDefaultLevelTest() {
        super(
                GitLabProjectUpdateDuoCodeReviewDefaultLevel.class,
                GitLabProjectUpdateDuoCodeReviewDefaultLevel::of,
                GitLabProjectUpdateDuoCodeReviewDefaultLevel::value,
                "unknown-value");
    }
}
