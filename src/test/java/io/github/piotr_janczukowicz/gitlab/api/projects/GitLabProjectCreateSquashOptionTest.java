package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateSquashOptionTest extends AbstractClosedStringEnumTest<GitLabProjectCreateSquashOption> {

    GitLabProjectCreateSquashOptionTest() {
        super(
                GitLabProjectCreateSquashOption.class,
                GitLabProjectCreateSquashOption::of,
                GitLabProjectCreateSquashOption::value,
                "unknown-value");
    }
}
