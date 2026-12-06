package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectIntegrationsWorkdayServicePayloadTest {

    private static GitLabProjectIntegrationsWorkdayServicePayloadBuilder valid() {
        return GitLabProjectIntegrationsWorkdayServicePayloadBuilder.builder(
                IntegrationsCatalogFixtures.projectIntegrationsWorkdayServicePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("peopleReportUrl", valid().peopleReportUrl(null)),
                Arguments.of("workforceUnitsReportUrl", valid().workforceUnitsReportUrl(null)),
                Arguments.of("tokenUrl", valid().tokenUrl(null)),
                Arguments.of("clientId", valid().clientId(null)),
                Arguments.of("clientSecret", valid().clientSecret(null)),
                Arguments.of("refreshToken", valid().refreshToken(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectIntegrationsWorkdayServicePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenClientSecretIsACredential() {
        final GitLabProjectIntegrationsWorkdayServicePayload value =
                GitLabProjectIntegrationsWorkdayServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsWorkdayServicePayload())
                        .clientSecret("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("clientSecret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.clientSecret()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenRefreshTokenIsACredential() {
        final GitLabProjectIntegrationsWorkdayServicePayload value =
                GitLabProjectIntegrationsWorkdayServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsWorkdayServicePayload())
                        .refreshToken("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("refreshToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.refreshToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
