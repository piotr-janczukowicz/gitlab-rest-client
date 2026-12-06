package io.github.piotr_janczukowicz.gitlab.api.suggestions;

import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabSuggestion;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabSuggestionsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabSuggestionsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabSuggestionsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void apply_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/suggestions/3000000000/apply",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabSuggestion.class, "suggestion.json")));

        final GitLabSuggestion result =
                call(api -> api.apply(3_000_000_000L, SuggestionsCatalogFixtures.suggestionsApplyPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.suggestion());
        HTTP.verifyRequested(PUT, "/api/v4/suggestions/3000000000/apply");
        HTTP.verifyBody(
                PUT,
                "/api/v4/suggestions/3000000000/apply",
                GitLabApiStubSupport.json(SuggestionsCatalogFixtures.suggestionsApplyPayload()));
        HTTP.verifyHeader(PUT, "/api/v4/suggestions/3000000000/apply", "Content-Type", "application/json");
    }

    @Test
    void apply_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/suggestions/3000000000/apply", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabSuggestionsApi, Object> request =
                api -> api.apply(3_000_000_000L, SuggestionsCatalogFixtures.suggestionsApplyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/suggestions/3000000000/apply");
    }

    @Test
    void applyWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/suggestions/3000000000/apply",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabSuggestion.class, "suggestion.json")));

        final GitLabSuggestion result = call(api -> api.apply(3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.suggestion());
        HTTP.verifyRequested(PUT, "/api/v4/suggestions/3000000000/apply");
        HTTP.verifyAbsentBody(PUT, "/api/v4/suggestions/3000000000/apply");
    }

    @Test
    void applyWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/suggestions/3000000000/apply", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabSuggestionsApi, Object> request = api -> api.apply(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/suggestions/3000000000/apply");
    }

    @Test
    void batchApply_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/suggestions/batch_apply",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabSuggestion.class, "suggestion.json") + "]"));

        final List<GitLabSuggestion> result =
                call(api -> api.batchApply(SuggestionsCatalogFixtures.suggestionsBatchApplyPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.suggestion());
        HTTP.verifyRequested(PUT, "/api/v4/suggestions/batch_apply");
        HTTP.verifyBody(
                PUT,
                "/api/v4/suggestions/batch_apply",
                GitLabApiStubSupport.json(SuggestionsCatalogFixtures.suggestionsBatchApplyPayload()));
        HTTP.verifyHeader(PUT, "/api/v4/suggestions/batch_apply", "Content-Type", "application/json");
    }
}
