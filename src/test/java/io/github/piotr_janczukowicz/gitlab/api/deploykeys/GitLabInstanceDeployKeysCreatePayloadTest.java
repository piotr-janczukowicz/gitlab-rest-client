package io.github.piotr_janczukowicz.gitlab.api.deploykeys;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceDeployKeysCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitLabInstanceDeployKeysCreatePayloadBuilder builder =
                GitLabInstanceDeployKeysCreatePayloadBuilder.builder(
                                DeployKeysCatalogFixtures.instanceDeployKeysCreatePayload())
                        .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitLabInstanceDeployKeysCreatePayloadBuilder builder =
                GitLabInstanceDeployKeysCreatePayloadBuilder.builder(
                                DeployKeysCatalogFixtures.instanceDeployKeysCreatePayload())
                        .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }
}
