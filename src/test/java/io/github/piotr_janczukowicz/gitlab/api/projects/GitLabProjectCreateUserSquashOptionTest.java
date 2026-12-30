package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserSquashOptionTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserSquashOption> {

    GitLabProjectCreateUserSquashOptionTest() {
        super(
                GitLabProjectCreateUserSquashOption.class,
                GitLabProjectCreateUserSquashOption::of,
                GitLabProjectCreateUserSquashOption::value,
                "unknown-value");
    }
}
