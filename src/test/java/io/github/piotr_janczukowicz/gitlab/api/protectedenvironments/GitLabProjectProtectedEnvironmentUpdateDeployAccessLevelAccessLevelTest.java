package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelAccessLevelTest
        extends AbstractClosedEnumTest<GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelAccessLevel, Integer> {

    GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelAccessLevelTest() {
        super(
                GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelAccessLevel.class,
                GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelAccessLevel::of,
                GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelAccessLevel::value,
                -12_345);
    }
}
