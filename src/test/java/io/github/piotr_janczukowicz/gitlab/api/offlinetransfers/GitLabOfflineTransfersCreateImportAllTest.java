package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOfflineTransfersCreateImportAllTest {

    @Test
    void constructor_shouldRefuseNull_whenDestinationNamespaceIsNull() {
        final GitLabOfflineTransfersCreateImportAllBuilder builder =
                GitLabOfflineTransfersCreateImportAllBuilder.builder(
                                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportAll())
                        .destinationNamespace(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("destinationNamespace");
    }
}
