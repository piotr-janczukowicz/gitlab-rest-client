package io.github.piotr_janczukowicz.gitlab.api.modelregistry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectModelRegistryAuthorizeFileByPathStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectModelRegistryAuthorizeFileByPathStatus> {

    GitLabProjectModelRegistryAuthorizeFileByPathStatusTest() {
        super(
                GitLabProjectModelRegistryAuthorizeFileByPathStatus.class,
                GitLabProjectModelRegistryAuthorizeFileByPathStatus::of,
                GitLabProjectModelRegistryAuthorizeFileByPathStatus::value,
                "unknown-value");
    }
}
