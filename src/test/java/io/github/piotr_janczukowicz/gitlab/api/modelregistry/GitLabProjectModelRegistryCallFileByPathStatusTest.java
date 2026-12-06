package io.github.piotr_janczukowicz.gitlab.api.modelregistry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectModelRegistryCallFileByPathStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectModelRegistryCallFileByPathStatus> {

    GitLabProjectModelRegistryCallFileByPathStatusTest() {
        super(
                GitLabProjectModelRegistryCallFileByPathStatus.class,
                GitLabProjectModelRegistryCallFileByPathStatus::of,
                GitLabProjectModelRegistryCallFileByPathStatus::value,
                "unknown-value");
    }
}
