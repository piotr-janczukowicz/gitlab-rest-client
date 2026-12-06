package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelAccessLevelTest
        extends AbstractClosedEnumTest<GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelAccessLevel, Integer> {

    GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelAccessLevelTest() {
        super(
                GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelAccessLevel.class,
                GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelAccessLevel::of,
                GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelAccessLevel::value,
                -12_345);
    }
}
