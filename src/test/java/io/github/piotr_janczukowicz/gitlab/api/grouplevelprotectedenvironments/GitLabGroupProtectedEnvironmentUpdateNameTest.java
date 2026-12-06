package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupProtectedEnvironmentUpdateNameTest
        extends AbstractClosedStringEnumTest<GitLabGroupProtectedEnvironmentUpdateName> {

    GitLabGroupProtectedEnvironmentUpdateNameTest() {
        super(
                GitLabGroupProtectedEnvironmentUpdateName.class,
                GitLabGroupProtectedEnvironmentUpdateName::of,
                GitLabGroupProtectedEnvironmentUpdateName::value,
                "unknown-value");
    }
}
