package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateDuoCodeReviewDefaultLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateDuoCodeReviewDefaultLevel> {

    GitLabProjectCreateDuoCodeReviewDefaultLevelTest() {
        super(
                GitLabProjectCreateDuoCodeReviewDefaultLevel.class,
                GitLabProjectCreateDuoCodeReviewDefaultLevel::of,
                GitLabProjectCreateDuoCodeReviewDefaultLevel::value,
                "unknown-value");
    }
}
