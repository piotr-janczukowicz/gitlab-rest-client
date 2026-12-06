package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupClusterUserCreatePlatformKubernetesAttributesAuthorizationTypeTest
        extends AbstractClosedStringEnumTest<
                GitLabGroupClusterUserCreatePlatformKubernetesAttributesAuthorizationType> {

    GitLabGroupClusterUserCreatePlatformKubernetesAttributesAuthorizationTypeTest() {
        super(
                GitLabGroupClusterUserCreatePlatformKubernetesAttributesAuthorizationType.class,
                GitLabGroupClusterUserCreatePlatformKubernetesAttributesAuthorizationType::of,
                GitLabGroupClusterUserCreatePlatformKubernetesAttributesAuthorizationType::value,
                "unknown-value");
    }
}
