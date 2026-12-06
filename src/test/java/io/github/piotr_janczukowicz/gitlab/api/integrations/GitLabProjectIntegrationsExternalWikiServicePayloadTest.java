package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectIntegrationsExternalWikiServicePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenExternalWikiUrlIsNull() {
        final GitLabProjectIntegrationsExternalWikiServicePayloadBuilder builder =
                GitLabProjectIntegrationsExternalWikiServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsExternalWikiServicePayload())
                        .externalWikiUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("externalWikiUrl");
    }
}
