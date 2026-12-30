package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateReviewerAssignmentStrategyTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateReviewerAssignmentStrategy> {

    GitLabProjectUpdateReviewerAssignmentStrategyTest() {
        super(
                GitLabProjectUpdateReviewerAssignmentStrategy.class,
                GitLabProjectUpdateReviewerAssignmentStrategy::of,
                GitLabProjectUpdateReviewerAssignmentStrategy::value,
                "unknown-value");
    }
}
