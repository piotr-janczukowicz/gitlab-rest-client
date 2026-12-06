package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOfflineTransfersCreateImportsGcsAdcConfigurationTest {

    @Test
    void constructor_shouldRefuseNull_whenGoogleProjectIsNull() {
        final GitLabOfflineTransfersCreateImportsGcsAdcConfigurationBuilder builder =
                GitLabOfflineTransfersCreateImportsGcsAdcConfigurationBuilder.builder(
                                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsGcsAdcConfiguration())
                        .googleProject(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("googleProject");
    }
}
