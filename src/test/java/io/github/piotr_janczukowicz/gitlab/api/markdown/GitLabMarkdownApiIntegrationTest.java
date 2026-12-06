package io.github.piotr_janczukowicz.gitlab.api.markdown;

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
class GitLabMarkdownApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabMarkdownApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabMarkdownApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/markdown",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMarkdown.class, "markdown.json")));

        final GitLabMarkdown result = call(api -> api.create(MarkdownCatalogFixtures.markdownCreatePayload()));

        assertThat(result).isEqualTo(MarkdownCatalogFixtures.markdown());
        HTTP.verifyRequested(POST, "/api/v4/markdown");
        HTTP.verifyBody(
                POST, "/api/v4/markdown", GitLabApiStubSupport.json(MarkdownCatalogFixtures.markdownCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/markdown", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/markdown", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabMarkdownApi, Object> request =
                api -> api.create(MarkdownCatalogFixtures.markdownCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/markdown");
    }
}
