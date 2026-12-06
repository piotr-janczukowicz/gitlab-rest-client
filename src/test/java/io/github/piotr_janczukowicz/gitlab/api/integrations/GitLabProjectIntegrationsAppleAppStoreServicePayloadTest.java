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
class GitLabProjectIntegrationsAppleAppStoreServicePayloadTest {

    private static GitLabProjectIntegrationsAppleAppStoreServicePayloadBuilder valid() {
        return GitLabProjectIntegrationsAppleAppStoreServicePayloadBuilder.builder(
                IntegrationsCatalogFixtures.projectIntegrationsAppleAppStoreServicePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("appStoreIssuerId", valid().appStoreIssuerId(null)),
                Arguments.of("appStoreKeyId", valid().appStoreKeyId(null)),
                Arguments.of("appStorePrivateKeyFileName", valid().appStorePrivateKeyFileName(null)),
                Arguments.of("appStorePrivateKey", valid().appStorePrivateKey(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectIntegrationsAppleAppStoreServicePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenAppStorePrivateKeyIsACredential() {
        final GitLabProjectIntegrationsAppleAppStoreServicePayload value =
                GitLabProjectIntegrationsAppleAppStoreServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsAppleAppStoreServicePayload())
                        .appStorePrivateKey("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("appStorePrivateKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.appStorePrivateKey()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
