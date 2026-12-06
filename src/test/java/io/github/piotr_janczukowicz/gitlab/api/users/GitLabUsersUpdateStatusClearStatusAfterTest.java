package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUsersUpdateStatusClearStatusAfterTest
        extends AbstractClosedStringEnumTest<GitLabUsersUpdateStatusClearStatusAfter> {

    GitLabUsersUpdateStatusClearStatusAfterTest() {
        super(
                GitLabUsersUpdateStatusClearStatusAfter.class,
                GitLabUsersUpdateStatusClearStatusAfter::of,
                GitLabUsersUpdateStatusClearStatusAfter::value,
                "unknown-value");
    }
}
