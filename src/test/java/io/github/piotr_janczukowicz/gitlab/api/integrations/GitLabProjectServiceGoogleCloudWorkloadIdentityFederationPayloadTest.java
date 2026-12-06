package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayloadTest {

    private static GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayloadBuilder valid() {
        return GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayloadBuilder.builder(
                IntegrationsCatalogFixtures.projectServiceGoogleCloudWorkloadIdentityFederationPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("workloadIdentityFederationProjectId", valid().workloadIdentityFederationProjectId(null)),
                Arguments.of(
                        "workloadIdentityFederationProjectNumber",
                        valid().workloadIdentityFederationProjectNumber(null)),
                Arguments.of("workloadIdentityPoolId", valid().workloadIdentityPoolId(null)),
                Arguments.of("workloadIdentityPoolProviderId", valid().workloadIdentityPoolProviderId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component,
            final GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
