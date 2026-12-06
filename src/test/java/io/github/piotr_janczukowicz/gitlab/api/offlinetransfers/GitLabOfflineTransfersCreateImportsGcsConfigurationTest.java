package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOfflineTransfersCreateImportsGcsConfigurationTest {

    @Test
    void constructor_shouldRefuseNull_whenGoogleProjectIsNull() {
        final GitLabOfflineTransfersCreateImportsGcsConfigurationBuilder builder =
                GitLabOfflineTransfersCreateImportsGcsConfigurationBuilder.builder(
                                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsGcsConfiguration())
                        .googleProject(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("googleProject");
    }

    @Test
    void constructor_shouldRefuseNull_whenGoogleJsonKeyStringIsNull() {
        final GitLabOfflineTransfersCreateImportsGcsConfigurationBuilder builder =
                GitLabOfflineTransfersCreateImportsGcsConfigurationBuilder.builder(
                                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsGcsConfiguration())
                        .googleJsonKeyString(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("googleJsonKeyString");
    }

    @Test
    void toString_shouldMaskTheValue_whenGoogleJsonKeyStringIsACredential() {
        final GitLabOfflineTransfersCreateImportsGcsConfiguration value =
                GitLabOfflineTransfersCreateImportsGcsConfigurationBuilder.builder(
                                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsGcsConfiguration())
                        .googleJsonKeyString("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("googleJsonKeyString=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.googleJsonKeyString()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
