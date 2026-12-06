package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectMergeRequestsCreateStatusCheckResponseStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectMergeRequestsCreateStatusCheckResponseStatus> {

    GitLabProjectMergeRequestsCreateStatusCheckResponseStatusTest() {
        super(
                GitLabProjectMergeRequestsCreateStatusCheckResponseStatus.class,
                GitLabProjectMergeRequestsCreateStatusCheckResponseStatus::of,
                GitLabProjectMergeRequestsCreateStatusCheckResponseStatus::value,
                "unknown-value");
    }
}
