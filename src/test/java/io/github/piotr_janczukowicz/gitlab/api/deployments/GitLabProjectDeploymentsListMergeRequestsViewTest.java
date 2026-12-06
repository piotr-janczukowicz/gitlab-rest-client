package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectDeploymentsListMergeRequestsViewTest
        extends AbstractClosedStringEnumTest<GitLabProjectDeploymentsListMergeRequestsView> {

    GitLabProjectDeploymentsListMergeRequestsViewTest() {
        super(
                GitLabProjectDeploymentsListMergeRequestsView.class,
                GitLabProjectDeploymentsListMergeRequestsView::of,
                GitLabProjectDeploymentsListMergeRequestsView::value,
                "unknown-value");
    }
}
