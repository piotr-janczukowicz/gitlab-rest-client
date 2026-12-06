package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabOfflineTransfersCreateExportsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBucketIsNull() {
        final GitLabOfflineTransfersCreateExportsPayloadBuilder builder =
                GitLabOfflineTransfersCreateExportsPayloadBuilder.builder(
                                OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsPayload())
                        .bucket(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("bucket");
    }

    @Test
    void constructor_shouldRefuseNull_whenEntitiesIsNull() {
        final GitLabOfflineTransfersCreateExportsPayloadBuilder builder =
                GitLabOfflineTransfersCreateExportsPayloadBuilder.builder(
                                OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsPayload())
                        .entities(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("entities");
    }

    @Test
    void constructor_shouldCopyEntities_whenSourceChanges() {
        final List<GitLabOfflineTransfersCreateExportsEntity> source =
                new ArrayList<>(List.of(OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsEntity()));
        final GitLabOfflineTransfersCreateExportsPayload value =
                GitLabOfflineTransfersCreateExportsPayloadBuilder.builder(
                                OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsPayload())
                        .entities(source)
                        .build();

        source.clear();

        assertThat(value.entities())
                .isEqualTo(List.of(OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsEntity()));
    }

    private static GitLabOfflineTransfersCreateExportsPayloadBuilder valid() {
        return GitLabOfflineTransfersCreateExportsPayloadBuilder.builder(
                OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsPayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(null),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "aws s3 configuration and s3 compatible configuration are given",
                        valid().awsS3Configuration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsAwsS3Configuration())
                                .s3CompatibleConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsS3CompatibleConfiguration())
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(null),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "aws s3 configuration and gcs configuration are given",
                        valid().awsS3Configuration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsAwsS3Configuration())
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(
                                        OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsGcsConfiguration())
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(null),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "aws s3 configuration and gcs hmac configuration are given",
                        valid().awsS3Configuration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsAwsS3Configuration())
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsGcsHmacConfiguration())
                                .gcsAdcConfiguration(null),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "aws s3 configuration and gcs adc configuration are given",
                        valid().awsS3Configuration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsAwsS3Configuration())
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsGcsAdcConfiguration()),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "s3 compatible configuration and gcs configuration are given",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsS3CompatibleConfiguration())
                                .gcsConfiguration(
                                        OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsGcsConfiguration())
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(null),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "s3 compatible configuration and gcs hmac configuration are given",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsS3CompatibleConfiguration())
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsGcsHmacConfiguration())
                                .gcsAdcConfiguration(null),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "s3 compatible configuration and gcs adc configuration are given",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsS3CompatibleConfiguration())
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsGcsAdcConfiguration()),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "gcs configuration and gcs hmac configuration are given",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(
                                        OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsGcsConfiguration())
                                .gcsHmacConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsGcsHmacConfiguration())
                                .gcsAdcConfiguration(null),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "gcs configuration and gcs adc configuration are given",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(
                                        OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsGcsConfiguration())
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsGcsAdcConfiguration()),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "gcs hmac configuration and gcs adc configuration are given",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsGcsHmacConfiguration())
                                .gcsAdcConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsGcsAdcConfiguration()),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabOfflineTransfersCreateExportsPayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only aws s3 configuration is given",
                        valid().awsS3Configuration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsAwsS3Configuration())
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(null)),
                Arguments.of(
                        "only s3 compatible configuration is given",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsS3CompatibleConfiguration())
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(null)),
                Arguments.of(
                        "only gcs configuration is given",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(
                                        OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsGcsConfiguration())
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(null)),
                Arguments.of(
                        "only gcs hmac configuration is given",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsGcsHmacConfiguration())
                                .gcsAdcConfiguration(null)),
                Arguments.of(
                        "only gcs adc configuration is given",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateExportsGcsAdcConfiguration())));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabOfflineTransfersCreateExportsPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
