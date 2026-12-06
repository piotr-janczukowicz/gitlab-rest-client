package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupIntegrationsEmailsOnPushPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRecipientsIsNull() {
        final GitLabGroupIntegrationsEmailsOnPushPayloadBuilder builder =
                GitLabGroupIntegrationsEmailsOnPushPayloadBuilder.builder(
                                GroupIntegrationsCatalogFixtures.groupIntegrationsEmailsOnPushPayload())
                        .recipients(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("recipients");
    }
}
