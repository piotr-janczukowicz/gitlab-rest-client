package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabProjectProtectedEnvironmentCreateDeployAccessLevelAccessLevelTest
        extends AbstractClosedEnumTest<GitLabProjectProtectedEnvironmentCreateDeployAccessLevelAccessLevel, Integer> {

    GitLabProjectProtectedEnvironmentCreateDeployAccessLevelAccessLevelTest() {
        super(
                GitLabProjectProtectedEnvironmentCreateDeployAccessLevelAccessLevel.class,
                GitLabProjectProtectedEnvironmentCreateDeployAccessLevelAccessLevel::of,
                GitLabProjectProtectedEnvironmentCreateDeployAccessLevelAccessLevel::value,
                -12_345);
    }
}
