package io.github.piotr_janczukowicz.gitlab.api.instanceclusters;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceClustersAddPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabInstanceClustersAddPayloadBuilder builder = GitLabInstanceClustersAddPayloadBuilder.builder(
                        InstanceClustersCatalogFixtures.instanceClustersAddPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenPlatformKubernetesAttributesIsNull() {
        final GitLabInstanceClustersAddPayloadBuilder builder = GitLabInstanceClustersAddPayloadBuilder.builder(
                        InstanceClustersCatalogFixtures.instanceClustersAddPayload())
                .platformKubernetesAttributes(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(NullPointerException.class)
                .hasMessageContaining("platformKubernetesAttributes");
    }
}
