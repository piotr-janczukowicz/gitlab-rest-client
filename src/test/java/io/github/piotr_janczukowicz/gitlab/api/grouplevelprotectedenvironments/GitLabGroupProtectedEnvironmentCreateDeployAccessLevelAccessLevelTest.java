package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupProtectedEnvironmentCreateDeployAccessLevelAccessLevelTest
        extends AbstractClosedEnumTest<GitLabGroupProtectedEnvironmentCreateDeployAccessLevelAccessLevel, Integer> {

    GitLabGroupProtectedEnvironmentCreateDeployAccessLevelAccessLevelTest() {
        super(
                GitLabGroupProtectedEnvironmentCreateDeployAccessLevelAccessLevel.class,
                GitLabGroupProtectedEnvironmentCreateDeployAccessLevelAccessLevel::of,
                GitLabGroupProtectedEnvironmentCreateDeployAccessLevelAccessLevel::value,
                -12_345);
    }
}
