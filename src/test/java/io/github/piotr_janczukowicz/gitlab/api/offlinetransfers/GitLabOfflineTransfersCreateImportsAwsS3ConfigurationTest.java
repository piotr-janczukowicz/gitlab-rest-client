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
class GitLabOfflineTransfersCreateImportsAwsS3ConfigurationTest {

    private static GitLabOfflineTransfersCreateImportsAwsS3ConfigurationBuilder valid() {
        return GitLabOfflineTransfersCreateImportsAwsS3ConfigurationBuilder.builder(
                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsAwsS3Configuration());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("awsAccessKeyId", valid().awsAccessKeyId(null)),
                Arguments.of("awsSecretAccessKey", valid().awsSecretAccessKey(null)),
                Arguments.of("region", valid().region(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabOfflineTransfersCreateImportsAwsS3ConfigurationBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenAwsSecretAccessKeyIsACredential() {
        final GitLabOfflineTransfersCreateImportsAwsS3Configuration value =
                GitLabOfflineTransfersCreateImportsAwsS3ConfigurationBuilder.builder(
                                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsAwsS3Configuration())
                        .awsSecretAccessKey("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("awsSecretAccessKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.awsSecretAccessKey()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
