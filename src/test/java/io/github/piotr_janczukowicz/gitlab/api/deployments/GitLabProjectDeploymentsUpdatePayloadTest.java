package io.github.piotr_janczukowicz.gitlab.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectDeploymentsUpdatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitLabProjectDeploymentsUpdatePayloadBuilder builder =
                GitLabProjectDeploymentsUpdatePayloadBuilder.builder(
                                DeploymentsCatalogFixtures.projectDeploymentsUpdatePayload())
                        .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }
}
