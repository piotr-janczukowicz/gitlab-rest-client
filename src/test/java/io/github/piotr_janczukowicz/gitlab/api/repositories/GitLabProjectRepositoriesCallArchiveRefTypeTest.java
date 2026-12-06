package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectRepositoriesCallArchiveRefTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectRepositoriesCallArchiveRefType> {

    GitLabProjectRepositoriesCallArchiveRefTypeTest() {
        super(
                GitLabProjectRepositoriesCallArchiveRefType.class,
                GitLabProjectRepositoriesCallArchiveRefType::of,
                GitLabProjectRepositoriesCallArchiveRefType::value,
                "unknown-value");
    }
}
