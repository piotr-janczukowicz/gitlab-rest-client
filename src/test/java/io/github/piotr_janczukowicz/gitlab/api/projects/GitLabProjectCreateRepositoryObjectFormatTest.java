package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateRepositoryObjectFormatTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateRepositoryObjectFormat> {

    GitLabProjectCreateRepositoryObjectFormatTest() {
        super(
                GitLabProjectCreateRepositoryObjectFormat.class,
                GitLabProjectCreateRepositoryObjectFormat::of,
                GitLabProjectCreateRepositoryObjectFormat::value,
                "unknown-value");
    }
}
