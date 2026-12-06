package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceTypeTest
        extends AbstractClosedEnumTest<
                GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType, Integer> {

    GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceTypeTest() {
        super(
                GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType.class,
                GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType::of,
                GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType::value,
                -12_345);
    }
}
