package io.github.piotr_janczukowicz.gitlab.api.tokenexchange;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAuthnTokenExchangeTest {

    @Test
    void toString_shouldMaskTheValue_whenAccessTokenIsACredential() {
        final GitLabAuthnTokenExchange value = GitLabAuthnTokenExchangeBuilder.builder(
                        TokenExchangeCatalogFixtures.authnTokenExchange())
                .accessToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("accessToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.accessToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabAuthnTokenExchange value = GitLabAuthnTokenExchangeBuilder.builder(
                        TokenExchangeCatalogFixtures.authnTokenExchange())
                .token("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("token=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.token()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
