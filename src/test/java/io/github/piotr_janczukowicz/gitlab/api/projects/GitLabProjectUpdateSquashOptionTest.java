package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateSquashOptionTest extends AbstractClosedStringEnumTest<GitLabProjectUpdateSquashOption> {

    GitLabProjectUpdateSquashOptionTest() {
        super(
                GitLabProjectUpdateSquashOption.class,
                GitLabProjectUpdateSquashOption::of,
                GitLabProjectUpdateSquashOption::value,
                "unknown-value");
    }
}
