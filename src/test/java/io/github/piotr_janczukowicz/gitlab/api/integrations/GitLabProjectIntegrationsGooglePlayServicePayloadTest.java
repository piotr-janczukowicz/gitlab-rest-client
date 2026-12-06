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
class GitLabProjectIntegrationsGooglePlayServicePayloadTest {

    private static GitLabProjectIntegrationsGooglePlayServicePayloadBuilder valid() {
        return GitLabProjectIntegrationsGooglePlayServicePayloadBuilder.builder(
                IntegrationsCatalogFixtures.projectIntegrationsGooglePlayServicePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("packageName", valid().packageName(null)),
                Arguments.of("serviceAccountKeyFileName", valid().serviceAccountKeyFileName(null)),
                Arguments.of("serviceAccountKey", valid().serviceAccountKey(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectIntegrationsGooglePlayServicePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenServiceAccountKeyIsACredential() {
        final GitLabProjectIntegrationsGooglePlayServicePayload value =
                GitLabProjectIntegrationsGooglePlayServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsGooglePlayServicePayload())
                        .serviceAccountKey("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("serviceAccountKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.serviceAccountKey()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
