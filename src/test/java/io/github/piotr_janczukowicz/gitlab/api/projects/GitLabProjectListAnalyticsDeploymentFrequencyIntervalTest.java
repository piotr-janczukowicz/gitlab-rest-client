package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectListAnalyticsDeploymentFrequencyIntervalTest
        extends AbstractClosedStringEnumTest<GitLabProjectListAnalyticsDeploymentFrequencyInterval> {

    GitLabProjectListAnalyticsDeploymentFrequencyIntervalTest() {
        super(
                GitLabProjectListAnalyticsDeploymentFrequencyInterval.class,
                GitLabProjectListAnalyticsDeploymentFrequencyInterval::of,
                GitLabProjectListAnalyticsDeploymentFrequencyInterval::value,
                "unknown-value");
    }
}
