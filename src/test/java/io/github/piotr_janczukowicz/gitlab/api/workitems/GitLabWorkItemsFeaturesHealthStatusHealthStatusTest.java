package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWorkItemsFeaturesHealthStatusHealthStatusTest
        extends AbstractOpenStringEnumTest<GitLabWorkItemsFeaturesHealthStatusHealthStatus> {

    GitLabWorkItemsFeaturesHealthStatusHealthStatusTest() {
        super(
                GitLabWorkItemsFeaturesHealthStatusHealthStatus.class,
                GitLabWorkItemsFeaturesHealthStatusHealthStatus::of,
                GitLabWorkItemsFeaturesHealthStatusHealthStatus::value,
                "unknown-value",
                GitLabWorkItemsFeaturesHealthStatusHealthStatus.UNRECOGNIZED);
    }
}
