package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupClusterUserCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabGroupClusterUserCreatePayloadBuilder builder = GitLabGroupClusterUserCreatePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupClusterUserCreatePayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenPlatformKubernetesAttributesIsNull() {
        final GitLabGroupClusterUserCreatePayloadBuilder builder = GitLabGroupClusterUserCreatePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupClusterUserCreatePayload())
                .platformKubernetesAttributes(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(NullPointerException.class)
                .hasMessageContaining("platformKubernetesAttributes");
    }
}
