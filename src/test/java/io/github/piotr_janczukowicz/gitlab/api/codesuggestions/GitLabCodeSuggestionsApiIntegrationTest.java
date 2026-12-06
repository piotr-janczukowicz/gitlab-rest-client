package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabCodeSuggestionsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitLabCodeSuggestionsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabCodeSuggestionsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void createCompletion_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/code_suggestions/completions", GitLabApiStubSupport.noContent());

        run(api -> api.createCompletion(CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionPayload()));

        HTTP.verifyRequested(POST, "/api/v4/code_suggestions/completions");
        HTTP.verifyBody(
                POST,
                "/api/v4/code_suggestions/completions",
                GitLabApiStubSupport.json(CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionPayload()));
        HTTP.verifyHeader(POST, "/api/v4/code_suggestions/completions", "Content-Type", "application/json");
    }

    @Test
    void createCompletion_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/code_suggestions/completions", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabCodeSuggestionsApi> request =
                api -> api.createCompletion(CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/code_suggestions/completions");
    }

    @Test
    void directAccess_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/code_suggestions/direct_access", GitLabApiStubSupport.noContent());

        run(api -> api.directAccess(CodeSuggestionsCatalogFixtures.codeSuggestionsDirectAccessPayload()));

        HTTP.verifyRequested(POST, "/api/v4/code_suggestions/direct_access");
        HTTP.verifyBody(
                POST,
                "/api/v4/code_suggestions/direct_access",
                GitLabApiStubSupport.json(CodeSuggestionsCatalogFixtures.codeSuggestionsDirectAccessPayload()));
        HTTP.verifyHeader(POST, "/api/v4/code_suggestions/direct_access", "Content-Type", "application/json");
    }

    @Test
    void directAccess_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/code_suggestions/direct_access", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabCodeSuggestionsApi> request =
                api -> api.directAccess(CodeSuggestionsCatalogFixtures.codeSuggestionsDirectAccessPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/code_suggestions/direct_access");
    }

    @Test
    void directAccessWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/code_suggestions/direct_access", GitLabApiStubSupport.noContent());

        run(GitLabCodeSuggestionsApi::directAccess);

        HTTP.verifyRequested(POST, "/api/v4/code_suggestions/direct_access");
        HTTP.verifyAbsentBody(POST, "/api/v4/code_suggestions/direct_access");
    }

    @Test
    void directAccessWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/code_suggestions/direct_access", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabCodeSuggestionsApi> request = GitLabCodeSuggestionsApi::directAccess;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/code_suggestions/direct_access");
    }

    @Test
    void enabled_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/code_suggestions/enabled", GitLabApiStubSupport.noContent());

        run(api -> api.enabled(CodeSuggestionsCatalogFixtures.codeSuggestionsEnabledPayload()));

        HTTP.verifyRequested(POST, "/api/v4/code_suggestions/enabled");
        HTTP.verifyBody(
                POST,
                "/api/v4/code_suggestions/enabled",
                GitLabApiStubSupport.json(CodeSuggestionsCatalogFixtures.codeSuggestionsEnabledPayload()));
        HTTP.verifyHeader(POST, "/api/v4/code_suggestions/enabled", "Content-Type", "application/json");
    }

    @Test
    void enabled_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/code_suggestions/enabled", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabCodeSuggestionsApi> request =
                api -> api.enabled(CodeSuggestionsCatalogFixtures.codeSuggestionsEnabledPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/code_suggestions/enabled");
    }

    @Test
    void createConnectionDetail_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/code_suggestions/connection_details", GitLabApiStubSupport.noContent());

        run(GitLabCodeSuggestionsApi::createConnectionDetail);

        HTTP.verifyRequested(POST, "/api/v4/code_suggestions/connection_details");
        HTTP.verifyAbsentBody(POST, "/api/v4/code_suggestions/connection_details");
    }

    @Test
    void createConnectionDetail_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/code_suggestions/connection_details", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabCodeSuggestionsApi> request = GitLabCodeSuggestionsApi::createConnectionDetail;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/code_suggestions/connection_details");
    }
}
