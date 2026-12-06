package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceTypeTest
        extends AbstractClosedEnumTest<
                GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType, Integer> {

    GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceTypeTest() {
        super(
                GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType.class,
                GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType::of,
                GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType::value,
                -12_345);
    }
}
