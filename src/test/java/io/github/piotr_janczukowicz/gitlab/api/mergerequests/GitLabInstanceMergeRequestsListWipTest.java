package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceMergeRequestsListWipTest extends AbstractClosedStringEnumTest<GitLabInstanceMergeRequestsListWip> {

    GitLabInstanceMergeRequestsListWipTest() {
        super(
                GitLabInstanceMergeRequestsListWip.class,
                GitLabInstanceMergeRequestsListWip::of,
                GitLabInstanceMergeRequestsListWip::value,
                "unknown-value");
    }
}
