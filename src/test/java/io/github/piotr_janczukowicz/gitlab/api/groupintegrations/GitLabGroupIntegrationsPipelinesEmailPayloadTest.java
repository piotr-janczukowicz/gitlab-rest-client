package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupIntegrationsPipelinesEmailPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRecipientsIsNull() {
        final GitLabGroupIntegrationsPipelinesEmailPayloadBuilder builder =
                GitLabGroupIntegrationsPipelinesEmailPayloadBuilder.builder(
                                GroupIntegrationsCatalogFixtures.groupIntegrationsPipelinesEmailPayload())
                        .recipients(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("recipients");
    }
}
