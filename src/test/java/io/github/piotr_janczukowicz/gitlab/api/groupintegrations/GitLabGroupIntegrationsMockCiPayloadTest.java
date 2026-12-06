package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupIntegrationsMockCiPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenMockServiceUrlIsNull() {
        final GitLabGroupIntegrationsMockCiPayloadBuilder builder = GitLabGroupIntegrationsMockCiPayloadBuilder.builder(
                        GroupIntegrationsCatalogFixtures.groupIntegrationsMockCiPayload())
                .mockServiceUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("mockServiceUrl");
    }
}
