package io.github.piotr_janczukowicz.gitlab.api.modelregistry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectModelRegistryAuthorizeFileStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectModelRegistryAuthorizeFileStatus> {

    GitLabProjectModelRegistryAuthorizeFileStatusTest() {
        super(
                GitLabProjectModelRegistryAuthorizeFileStatus.class,
                GitLabProjectModelRegistryAuthorizeFileStatus::of,
                GitLabProjectModelRegistryAuthorizeFileStatus::value,
                "unknown-value");
    }
}
