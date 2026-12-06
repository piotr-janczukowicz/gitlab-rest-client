package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupProtectedEnvironmentCreateNameTest
        extends AbstractClosedStringEnumTest<GitLabGroupProtectedEnvironmentCreateName> {

    GitLabGroupProtectedEnvironmentCreateNameTest() {
        super(
                GitLabGroupProtectedEnvironmentCreateName.class,
                GitLabGroupProtectedEnvironmentCreateName::of,
                GitLabGroupProtectedEnvironmentCreateName::value,
                "unknown-value");
    }
}
