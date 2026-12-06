package io.github.piotr_janczukowicz.gitlab.api.projectclusters;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectClusterUserCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectClusterUserCreatePayloadBuilder builder =
                GitLabProjectClusterUserCreatePayloadBuilder.builder(
                                ProjectClustersCatalogFixtures.projectClusterUserCreatePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenPlatformKubernetesAttributesIsNull() {
        final GitLabProjectClusterUserCreatePayloadBuilder builder =
                GitLabProjectClusterUserCreatePayloadBuilder.builder(
                                ProjectClustersCatalogFixtures.projectClusterUserCreatePayload())
                        .platformKubernetesAttributes(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(NullPointerException.class)
                .hasMessageContaining("platformKubernetesAttributes");
    }
}
