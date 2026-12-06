package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceTypeTest
        extends AbstractClosedEnumTest<
                GitLabGroupProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType, Integer> {

    GitLabGroupProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceTypeTest() {
        super(
                GitLabGroupProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType.class,
                GitLabGroupProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType::of,
                GitLabGroupProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType::value,
                -12_345);
    }
}
