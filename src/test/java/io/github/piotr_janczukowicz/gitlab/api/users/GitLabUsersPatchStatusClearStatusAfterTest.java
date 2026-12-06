package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUsersPatchStatusClearStatusAfterTest
        extends AbstractClosedStringEnumTest<GitLabUsersPatchStatusClearStatusAfter> {

    GitLabUsersPatchStatusClearStatusAfterTest() {
        super(
                GitLabUsersPatchStatusClearStatusAfter.class,
                GitLabUsersPatchStatusClearStatusAfter::of,
                GitLabUsersPatchStatusClearStatusAfter::value,
                "unknown-value");
    }
}
