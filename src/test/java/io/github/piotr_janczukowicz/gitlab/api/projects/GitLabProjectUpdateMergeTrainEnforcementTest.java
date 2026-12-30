package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateMergeTrainEnforcementTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateMergeTrainEnforcement> {

    GitLabProjectUpdateMergeTrainEnforcementTest() {
        super(
                GitLabProjectUpdateMergeTrainEnforcement.class,
                GitLabProjectUpdateMergeTrainEnforcement::of,
                GitLabProjectUpdateMergeTrainEnforcement::value,
                "unknown-value");
    }
}
