package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectMergeRequestsListWipTest extends AbstractClosedStringEnumTest<GitLabProjectMergeRequestsListWip> {

    GitLabProjectMergeRequestsListWipTest() {
        super(
                GitLabProjectMergeRequestsListWip.class,
                GitLabProjectMergeRequestsListWip::of,
                GitLabProjectMergeRequestsListWip::value,
                "unknown-value");
    }
}
