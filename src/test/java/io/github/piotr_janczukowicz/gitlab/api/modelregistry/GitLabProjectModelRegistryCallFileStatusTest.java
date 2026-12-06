package io.github.piotr_janczukowicz.gitlab.api.modelregistry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectModelRegistryCallFileStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectModelRegistryCallFileStatus> {

    GitLabProjectModelRegistryCallFileStatusTest() {
        super(
                GitLabProjectModelRegistryCallFileStatus.class,
                GitLabProjectModelRegistryCallFileStatus::of,
                GitLabProjectModelRegistryCallFileStatus::value,
                "unknown-value");
    }
}
