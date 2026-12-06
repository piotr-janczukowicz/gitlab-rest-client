package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabProjectProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceTypeTest
        extends AbstractClosedEnumTest<
                GitLabProjectProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType, Integer> {

    GitLabProjectProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceTypeTest() {
        super(
                GitLabProjectProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType.class,
                GitLabProjectProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType::of,
                GitLabProjectProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType::value,
                -12_345);
    }
}
