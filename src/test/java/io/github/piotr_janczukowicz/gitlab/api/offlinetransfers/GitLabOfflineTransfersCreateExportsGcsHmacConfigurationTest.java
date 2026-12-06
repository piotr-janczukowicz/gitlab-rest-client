package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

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
class GitLabOfflineTransfersCreateExportsGcsHmacConfigurationTest {

    private static GitLabOfflineTransfersCreateExportsGcsHmacConfigurationBuilder valid() {
        return GitLabOfflineTransfersCreateExportsGcsHmacConfigurationBuilder.builder(
                OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsGcsHmacConfiguration());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("googleStorageAccessKeyId", valid().googleStorageAccessKeyId(null)),
                Arguments.of("googleStorageSecretAccessKey", valid().googleStorageSecretAccessKey(null)),
                Arguments.of("region", valid().region(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabOfflineTransfersCreateExportsGcsHmacConfigurationBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenGoogleStorageSecretAccessKeyIsACredential() {
        final GitLabOfflineTransfersCreateExportsGcsHmacConfiguration value =
                GitLabOfflineTransfersCreateExportsGcsHmacConfigurationBuilder.builder(
                                OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsGcsHmacConfiguration())
                        .googleStorageSecretAccessKey("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("googleStorageSecretAccessKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.googleStorageSecretAccessKey()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
