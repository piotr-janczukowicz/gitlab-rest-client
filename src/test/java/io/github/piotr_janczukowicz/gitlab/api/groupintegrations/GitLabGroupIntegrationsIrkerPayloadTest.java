package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupIntegrationsIrkerPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRecipientsIsNull() {
        final GitLabGroupIntegrationsIrkerPayloadBuilder builder = GitLabGroupIntegrationsIrkerPayloadBuilder.builder(
                        GroupIntegrationsCatalogFixtures.groupIntegrationsIrkerPayload())
                .recipients(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("recipients");
    }
}
