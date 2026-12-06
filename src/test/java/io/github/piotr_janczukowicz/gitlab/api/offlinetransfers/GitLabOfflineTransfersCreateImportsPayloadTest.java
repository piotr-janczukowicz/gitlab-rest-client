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
class GitLabOfflineTransfersCreateImportsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBucketIsNull() {
        final GitLabOfflineTransfersCreateImportsPayloadBuilder builder =
                GitLabOfflineTransfersCreateImportsPayloadBuilder.builder(
                                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsPayload())
                        .bucket(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("bucket");
    }

    @Test
    void constructor_shouldRefuseNull_whenExportPrefixIsNull() {
        final GitLabOfflineTransfersCreateImportsPayloadBuilder builder =
                GitLabOfflineTransfersCreateImportsPayloadBuilder.builder(
                                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsPayload())
                        .exportPrefix(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("exportPrefix");
    }

    @Test
    void constructor_shouldCopyEntities_whenSourceChanges() {
        final List<GitLabOfflineTransfersCreateImportsEntity> source =
                new ArrayList<>(List.of(OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsEntity()));
        final GitLabOfflineTransfersCreateImportsPayload value =
                GitLabOfflineTransfersCreateImportsPayloadBuilder.builder(
                                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsPayload())
                        .importAll(null)
                        .entities(source)
                        .build();

        source.clear();

        assertThat(value.entities())
                .isEqualTo(List.of(OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsEntity()));
    }

    private static GitLabOfflineTransfersCreateImportsPayloadBuilder valid() {
        return GitLabOfflineTransfersCreateImportsPayloadBuilder.builder(
                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsPayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given in aws s3 configuration group",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(null),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "aws s3 configuration and s3 compatible configuration are given in aws s3 configuration group",
                        valid().awsS3Configuration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsAwsS3Configuration())
                                .s3CompatibleConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsS3CompatibleConfiguration())
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(null),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "aws s3 configuration and gcs configuration are given in aws s3 configuration group",
                        valid().awsS3Configuration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsAwsS3Configuration())
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(
                                        OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsGcsConfiguration())
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(null),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "aws s3 configuration and gcs hmac configuration are given in aws s3 configuration group",
                        valid().awsS3Configuration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsAwsS3Configuration())
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsGcsHmacConfiguration())
                                .gcsAdcConfiguration(null),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "aws s3 configuration and gcs adc configuration are given in aws s3 configuration group",
                        valid().awsS3Configuration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsAwsS3Configuration())
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsGcsAdcConfiguration()),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "s3 compatible configuration and gcs configuration are given in aws s3 configuration group",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsS3CompatibleConfiguration())
                                .gcsConfiguration(
                                        OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsGcsConfiguration())
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(null),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "s3 compatible configuration and gcs hmac configuration are given in aws s3 configuration group",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsS3CompatibleConfiguration())
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsGcsHmacConfiguration())
                                .gcsAdcConfiguration(null),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "s3 compatible configuration and gcs adc configuration are given in aws s3 configuration group",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsS3CompatibleConfiguration())
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsGcsAdcConfiguration()),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "gcs configuration and gcs hmac configuration are given in aws s3 configuration group",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(
                                        OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsGcsConfiguration())
                                .gcsHmacConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsGcsHmacConfiguration())
                                .gcsAdcConfiguration(null),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "gcs configuration and gcs adc configuration are given in aws s3 configuration group",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(
                                        OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsGcsConfiguration())
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsGcsAdcConfiguration()),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "gcs hmac configuration and gcs adc configuration are given in aws s3 configuration group",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsGcsHmacConfiguration())
                                .gcsAdcConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsGcsAdcConfiguration()),
                        "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required"),
                Arguments.of(
                        "no required set is given in entities group",
                        valid().entities(null).importAll(null),
                        "exactly one of entities or importAll is required"),
                Arguments.of(
                        "entities and import all are given in entities group",
                        valid().entities(List.of(OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsEntity()))
                                .importAll(OfflineTransfersCatalogFixtures.offlineTransfersCreateImportAll()),
                        "exactly one of entities or importAll is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabOfflineTransfersCreateImportsPayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only aws s3 configuration is given in aws s3 configuration group",
                        valid().awsS3Configuration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsAwsS3Configuration())
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(null)),
                Arguments.of(
                        "only s3 compatible configuration is given in aws s3 configuration group",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsS3CompatibleConfiguration())
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(null)),
                Arguments.of(
                        "only gcs configuration is given in aws s3 configuration group",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(
                                        OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsGcsConfiguration())
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(null)),
                Arguments.of(
                        "only gcs hmac configuration is given in aws s3 configuration group",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsGcsHmacConfiguration())
                                .gcsAdcConfiguration(null)),
                Arguments.of(
                        "only gcs adc configuration is given in aws s3 configuration group",
                        valid().awsS3Configuration(null)
                                .s3CompatibleConfiguration(null)
                                .gcsConfiguration(null)
                                .gcsHmacConfiguration(null)
                                .gcsAdcConfiguration(
                                        OfflineTransfersCatalogFixtures
                                                .offlineTransfersCreateImportsGcsAdcConfiguration())),
                Arguments.of(
                        "only entities is given in entities group",
                        valid().entities(List.of(OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsEntity()))
                                .importAll(null)),
                Arguments.of(
                        "only import all is given in entities group",
                        valid().entities(null)
                                .importAll(OfflineTransfersCatalogFixtures.offlineTransfersCreateImportAll())));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabOfflineTransfersCreateImportsPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
