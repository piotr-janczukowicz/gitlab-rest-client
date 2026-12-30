package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupUpdateDuoCodeReviewDefaultLevelTest
        extends AbstractClosedStringEnumTest<GitLabGroupUpdateDuoCodeReviewDefaultLevel> {

    GitLabGroupUpdateDuoCodeReviewDefaultLevelTest() {
        super(
                GitLabGroupUpdateDuoCodeReviewDefaultLevel.class,
                GitLabGroupUpdateDuoCodeReviewDefaultLevel::of,
                GitLabGroupUpdateDuoCodeReviewDefaultLevel::value,
                "unknown-value");
    }
}
