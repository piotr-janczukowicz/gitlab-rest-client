package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOfflineTransfersCreateExportsEntityTest {

    @Test
    void constructor_shouldRefuseNull_whenFullPathIsNull() {
        final GitLabOfflineTransfersCreateExportsEntityBuilder builder =
                GitLabOfflineTransfersCreateExportsEntityBuilder.builder(
                                OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsEntity())
                        .fullPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullPath");
    }
}
