package io.github.piotr_janczukowicz.gitlab.api.tokenexchange;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class TokenExchangeCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAuthnTokenExchangeIsCopied() {
        final GitLabAuthnTokenExchange fixture = TokenExchangeCatalogFixtures.authnTokenExchange();

        assertThat(GitLabAuthnTokenExchangeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTokenExchangeCreatePayloadIsCopied() {
        final GitLabTokenExchangeCreatePayload fixture = TokenExchangeCatalogFixtures.tokenExchangeCreatePayload();

        assertThat(GitLabTokenExchangeCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
