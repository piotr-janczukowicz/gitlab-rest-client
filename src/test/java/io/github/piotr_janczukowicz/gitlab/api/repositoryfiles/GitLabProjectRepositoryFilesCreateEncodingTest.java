package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectRepositoryFilesCreateEncodingTest
        extends AbstractClosedStringEnumTest<GitLabProjectRepositoryFilesCreateEncoding> {

    GitLabProjectRepositoryFilesCreateEncodingTest() {
        super(
                GitLabProjectRepositoryFilesCreateEncoding.class,
                GitLabProjectRepositoryFilesCreateEncoding::of,
                GitLabProjectRepositoryFilesCreateEncoding::value,
                "unknown-value");
    }
}
