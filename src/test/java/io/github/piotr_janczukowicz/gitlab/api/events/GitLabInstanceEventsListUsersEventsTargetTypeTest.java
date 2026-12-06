package io.github.piotr_janczukowicz.gitlab.api.events;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceEventsListUsersEventsTargetTypeTest
        extends AbstractClosedStringEnumTest<GitLabInstanceEventsListUsersEventsTargetType> {

    GitLabInstanceEventsListUsersEventsTargetTypeTest() {
        super(
                GitLabInstanceEventsListUsersEventsTargetType.class,
                GitLabInstanceEventsListUsersEventsTargetType::of,
                GitLabInstanceEventsListUsersEventsTargetType::value,
                "unknown-value");
    }
}
