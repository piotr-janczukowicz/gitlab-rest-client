package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupLevelProtectedEnvironmentsGetNameTest
        extends AbstractClosedStringEnumTest<GitLabGroupLevelProtectedEnvironmentsGetName> {

    GitLabGroupLevelProtectedEnvironmentsGetNameTest() {
        super(
                GitLabGroupLevelProtectedEnvironmentsGetName.class,
                GitLabGroupLevelProtectedEnvironmentsGetName::of,
                GitLabGroupLevelProtectedEnvironmentsGetName::value,
                "unknown-value");
    }
}
