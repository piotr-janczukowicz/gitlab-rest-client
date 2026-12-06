package io.github.piotr_janczukowicz.gitlab.api.tokenexchange;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTokenExchangeCreatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenExpiresInIsBelowTheMinimum() {
        final GitLabTokenExchangeCreatePayloadBuilder builder = GitLabTokenExchangeCreatePayloadBuilder.builder(
                        TokenExchangeCatalogFixtures.tokenExchangeCreatePayload())
                .expiresIn(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenExpiresInIsTheMinimum() {
        final GitLabTokenExchangeCreatePayloadBuilder builder = GitLabTokenExchangeCreatePayloadBuilder.builder(
                        TokenExchangeCatalogFixtures.tokenExchangeCreatePayload())
                .expiresIn(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenExpiresInIsAboveTheMaximum() {
        final GitLabTokenExchangeCreatePayloadBuilder builder = GitLabTokenExchangeCreatePayloadBuilder.builder(
                        TokenExchangeCatalogFixtures.tokenExchangeCreatePayload())
                .expiresIn(43_201);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenExpiresInIsTheMaximum() {
        final GitLabTokenExchangeCreatePayloadBuilder builder = GitLabTokenExchangeCreatePayloadBuilder.builder(
                        TokenExchangeCatalogFixtures.tokenExchangeCreatePayload())
                .expiresIn(43_200);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenResourceIsTooLong() {
        final GitLabTokenExchangeCreatePayloadBuilder builder = GitLabTokenExchangeCreatePayloadBuilder.builder(
                        TokenExchangeCatalogFixtures.tokenExchangeCreatePayload())
                .resource("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenResourceHasTheMaximumLength() {
        final GitLabTokenExchangeCreatePayloadBuilder builder = GitLabTokenExchangeCreatePayloadBuilder.builder(
                        TokenExchangeCatalogFixtures.tokenExchangeCreatePayload())
                .resource("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenScopeIsTooLong() {
        final GitLabTokenExchangeCreatePayloadBuilder builder = GitLabTokenExchangeCreatePayloadBuilder.builder(
                        TokenExchangeCatalogFixtures.tokenExchangeCreatePayload())
                .scope("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenScopeHasTheMaximumLength() {
        final GitLabTokenExchangeCreatePayloadBuilder builder = GitLabTokenExchangeCreatePayloadBuilder.builder(
                        TokenExchangeCatalogFixtures.tokenExchangeCreatePayload())
                .scope("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
