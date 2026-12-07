package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectRepositoryFilesUpdateEncodingTest
        extends AbstractClosedStringEnumTest<GitLabProjectRepositoryFilesUpdateEncoding> {

    GitLabProjectRepositoryFilesUpdateEncodingTest() {
        super(
                GitLabProjectRepositoryFilesUpdateEncoding.class,
                GitLabProjectRepositoryFilesUpdateEncoding::of,
                GitLabProjectRepositoryFilesUpdateEncoding::value,
                "unknown-value");
    }
}
