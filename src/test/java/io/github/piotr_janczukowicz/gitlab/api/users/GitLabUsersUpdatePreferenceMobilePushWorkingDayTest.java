package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUsersUpdatePreferenceMobilePushWorkingDayTest
        extends AbstractClosedStringEnumTest<GitLabUsersUpdatePreferenceMobilePushWorkingDay> {

    GitLabUsersUpdatePreferenceMobilePushWorkingDayTest() {
        super(
                GitLabUsersUpdatePreferenceMobilePushWorkingDay.class,
                GitLabUsersUpdatePreferenceMobilePushWorkingDay::of,
                GitLabUsersUpdatePreferenceMobilePushWorkingDay::value,
                "unknown-value");
    }
}
