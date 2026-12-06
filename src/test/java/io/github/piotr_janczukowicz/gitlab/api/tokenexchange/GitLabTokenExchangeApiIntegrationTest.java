package io.github.piotr_janczukowicz.gitlab.api.tokenexchange;

import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabTokenExchangeApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabTokenExchangeApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabTokenExchangeApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/token_exchange",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabAuthnTokenExchange.class, "authn-token-exchange.json")));

        final GitLabAuthnTokenExchange result =
                call(api -> api.create(TokenExchangeCatalogFixtures.tokenExchangeCreatePayload()));

        assertThat(result).isEqualTo(TokenExchangeCatalogFixtures.authnTokenExchange());
        HTTP.verifyRequested(POST, "/api/v4/token_exchange");
        HTTP.verifyBody(
                POST,
                "/api/v4/token_exchange",
                GitLabApiStubSupport.json(TokenExchangeCatalogFixtures.tokenExchangeCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/token_exchange", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/token_exchange", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabTokenExchangeApi, Object> request =
                api -> api.create(TokenExchangeCatalogFixtures.tokenExchangeCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/token_exchange");
    }

    @Test
    void createWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/token_exchange",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabAuthnTokenExchange.class, "authn-token-exchange.json")));

        final GitLabAuthnTokenExchange result = call(GitLabTokenExchangeApi::create);

        assertThat(result).isEqualTo(TokenExchangeCatalogFixtures.authnTokenExchange());
        HTTP.verifyRequested(POST, "/api/v4/token_exchange");
        HTTP.verifyAbsentBody(POST, "/api/v4/token_exchange");
    }

    @Test
    void createWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/token_exchange", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabTokenExchangeApi, Object> request = GitLabTokenExchangeApi::create;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/token_exchange");
    }
}
