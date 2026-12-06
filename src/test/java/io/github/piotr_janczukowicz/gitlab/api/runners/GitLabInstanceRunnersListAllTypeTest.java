package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceRunnersListAllTypeTest extends AbstractClosedStringEnumTest<GitLabInstanceRunnersListAllType> {

    GitLabInstanceRunnersListAllTypeTest() {
        super(
                GitLabInstanceRunnersListAllType.class,
                GitLabInstanceRunnersListAllType::of,
                GitLabInstanceRunnersListAllType::value,
                "unknown-value");
    }
}
