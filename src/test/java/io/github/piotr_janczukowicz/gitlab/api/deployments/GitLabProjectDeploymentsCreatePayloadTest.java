package io.github.piotr_janczukowicz.gitlab.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectDeploymentsCreatePayloadTest {

    private static GitLabProjectDeploymentsCreatePayloadBuilder valid() {
        return GitLabProjectDeploymentsCreatePayloadBuilder.builder(
                DeploymentsCatalogFixtures.projectDeploymentsCreatePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("environment", valid().environment(null)),
                Arguments.of("sha", valid().sha(null)),
                Arguments.of("ref", valid().ref(null)),
                Arguments.of("status", valid().status(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectDeploymentsCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenEnvironmentIsTooShort() {
        final GitLabProjectDeploymentsCreatePayloadBuilder builder =
                GitLabProjectDeploymentsCreatePayloadBuilder.builder(
                                DeploymentsCatalogFixtures.projectDeploymentsCreatePayload())
                        .environment("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenEnvironmentHasTheMinimumLength() {
        final GitLabProjectDeploymentsCreatePayloadBuilder builder =
                GitLabProjectDeploymentsCreatePayloadBuilder.builder(
                                DeploymentsCatalogFixtures.projectDeploymentsCreatePayload())
                        .environment("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenShaIsTooShort() {
        final GitLabProjectDeploymentsCreatePayloadBuilder builder =
                GitLabProjectDeploymentsCreatePayloadBuilder.builder(
                                DeploymentsCatalogFixtures.projectDeploymentsCreatePayload())
                        .sha("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenShaHasTheMinimumLength() {
        final GitLabProjectDeploymentsCreatePayloadBuilder builder =
                GitLabProjectDeploymentsCreatePayloadBuilder.builder(
                                DeploymentsCatalogFixtures.projectDeploymentsCreatePayload())
                        .sha("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenRefIsTooShort() {
        final GitLabProjectDeploymentsCreatePayloadBuilder builder =
                GitLabProjectDeploymentsCreatePayloadBuilder.builder(
                                DeploymentsCatalogFixtures.projectDeploymentsCreatePayload())
                        .ref("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRefHasTheMinimumLength() {
        final GitLabProjectDeploymentsCreatePayloadBuilder builder =
                GitLabProjectDeploymentsCreatePayloadBuilder.builder(
                                DeploymentsCatalogFixtures.projectDeploymentsCreatePayload())
                        .ref("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
