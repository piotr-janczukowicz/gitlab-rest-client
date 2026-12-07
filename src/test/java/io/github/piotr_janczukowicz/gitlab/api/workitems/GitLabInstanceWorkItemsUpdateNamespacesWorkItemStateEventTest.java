package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsUpdateNamespacesWorkItemStateEventTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsUpdateNamespacesWorkItemStateEvent> {

    GitLabInstanceWorkItemsUpdateNamespacesWorkItemStateEventTest() {
        super(
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemStateEvent.class,
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemStateEvent::of,
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemStateEvent::value,
                "unknown-value");
    }
}
