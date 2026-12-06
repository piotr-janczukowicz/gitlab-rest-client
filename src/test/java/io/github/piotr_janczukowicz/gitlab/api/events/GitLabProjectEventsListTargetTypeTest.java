package io.github.piotr_janczukowicz.gitlab.api.events;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectEventsListTargetTypeTest extends AbstractClosedStringEnumTest<GitLabProjectEventsListTargetType> {

    GitLabProjectEventsListTargetTypeTest() {
        super(
                GitLabProjectEventsListTargetType.class,
                GitLabProjectEventsListTargetType::of,
                GitLabProjectEventsListTargetType::value,
                "unknown-value");
    }
}
