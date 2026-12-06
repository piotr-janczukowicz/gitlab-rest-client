package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabActiveContextUpdateCodeEnabledNamespaceStateTest
        extends AbstractClosedStringEnumTest<GitLabActiveContextUpdateCodeEnabledNamespaceState> {

    GitLabActiveContextUpdateCodeEnabledNamespaceStateTest() {
        super(
                GitLabActiveContextUpdateCodeEnabledNamespaceState.class,
                GitLabActiveContextUpdateCodeEnabledNamespaceState::of,
                GitLabActiveContextUpdateCodeEnabledNamespaceState::value,
                "unknown-value");
    }
}
