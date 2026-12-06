package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupMergeRequestsListWipTest extends AbstractClosedStringEnumTest<GitLabGroupMergeRequestsListWip> {

    GitLabGroupMergeRequestsListWipTest() {
        super(
                GitLabGroupMergeRequestsListWip.class,
                GitLabGroupMergeRequestsListWip::of,
                GitLabGroupMergeRequestsListWip::value,
                "unknown-value");
    }
}
