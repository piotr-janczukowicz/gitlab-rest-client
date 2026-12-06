package io.github.piotr_janczukowicz.gitlab.api.dependencies;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectDependenciesListPackageManagerTest
        extends AbstractClosedStringEnumTest<GitLabProjectDependenciesListPackageManager> {

    GitLabProjectDependenciesListPackageManagerTest() {
        super(
                GitLabProjectDependenciesListPackageManager.class,
                GitLabProjectDependenciesListPackageManager::of,
                GitLabProjectDependenciesListPackageManager::value,
                "unknown-value");
    }
}
