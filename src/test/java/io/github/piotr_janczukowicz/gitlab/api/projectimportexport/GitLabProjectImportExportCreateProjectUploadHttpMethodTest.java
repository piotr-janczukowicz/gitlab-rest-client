package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectImportExportCreateProjectUploadHttpMethodTest
        extends AbstractClosedStringEnumTest<GitLabProjectImportExportCreateProjectUploadHttpMethod> {

    GitLabProjectImportExportCreateProjectUploadHttpMethodTest() {
        super(
                GitLabProjectImportExportCreateProjectUploadHttpMethod.class,
                GitLabProjectImportExportCreateProjectUploadHttpMethod::of,
                GitLabProjectImportExportCreateProjectUploadHttpMethod::value,
                "unknown-value");
    }
}
