package io.github.piotr_janczukowicz.gitlab.api.instanceclusters;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceClustersAddPlatformKubernetesAttributesAuthorizationTypeTest
        extends AbstractClosedStringEnumTest<GitLabInstanceClustersAddPlatformKubernetesAttributesAuthorizationType> {

    GitLabInstanceClustersAddPlatformKubernetesAttributesAuthorizationTypeTest() {
        super(
                GitLabInstanceClustersAddPlatformKubernetesAttributesAuthorizationType.class,
                GitLabInstanceClustersAddPlatformKubernetesAttributesAuthorizationType::of,
                GitLabInstanceClustersAddPlatformKubernetesAttributesAuthorizationType::value,
                "unknown-value");
    }
}
