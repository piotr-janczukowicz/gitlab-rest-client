package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserRepositoryObjectFormatTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserRepositoryObjectFormat> {

    GitLabProjectCreateUserRepositoryObjectFormatTest() {
        super(
                GitLabProjectCreateUserRepositoryObjectFormat.class,
                GitLabProjectCreateUserRepositoryObjectFormat::of,
                GitLabProjectCreateUserRepositoryObjectFormat::value,
                "unknown-value");
    }
}
