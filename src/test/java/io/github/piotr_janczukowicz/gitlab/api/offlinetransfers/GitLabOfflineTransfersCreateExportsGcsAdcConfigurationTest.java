package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOfflineTransfersCreateExportsGcsAdcConfigurationTest {

    @Test
    void constructor_shouldRefuseNull_whenGoogleProjectIsNull() {
        final GitLabOfflineTransfersCreateExportsGcsAdcConfigurationBuilder builder =
                GitLabOfflineTransfersCreateExportsGcsAdcConfigurationBuilder.builder(
                                OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsGcsAdcConfiguration())
                        .googleProject(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("googleProject");
    }
}
