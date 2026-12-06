package io.github.piotr_janczukowicz.gitlab.api.projectclusters;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectClusterUserCreatePlatformKubernetesAttributesAuthorizationTypeTest
        extends AbstractClosedStringEnumTest<
                GitLabProjectClusterUserCreatePlatformKubernetesAttributesAuthorizationType> {

    GitLabProjectClusterUserCreatePlatformKubernetesAttributesAuthorizationTypeTest() {
        super(
                GitLabProjectClusterUserCreatePlatformKubernetesAttributesAuthorizationType.class,
                GitLabProjectClusterUserCreatePlatformKubernetesAttributesAuthorizationType::of,
                GitLabProjectClusterUserCreatePlatformKubernetesAttributesAuthorizationType::value,
                "unknown-value");
    }
}
