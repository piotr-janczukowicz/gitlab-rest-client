package io.github.piotr_janczukowicz.gitlab.api.appearance;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabAppearanceApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabAppearanceApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabAppearanceApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/application/appearance",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAppearance.class, "appearance.json")));

        final GitLabAppearance result = call(GitLabAppearanceApi::get);

        assertThat(result).isEqualTo(AppearanceCatalogFixtures.appearance());
        HTTP.verifyRequested(GET, "/api/v4/application/appearance");
        HTTP.verifyAbsentBody(GET, "/api/v4/application/appearance");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/application/appearance", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabAppearanceApi, Object> request = GitLabAppearanceApi::get;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/application/appearance");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/application/appearance",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAppearance.class, "appearance.json")));

        final GitLabAppearance result = call(api ->
                api.update(MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(AppearanceCatalogFixtures.appearance());
        HTTP.verifyRequested(PUT, "/api/v4/application/appearance");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/application/appearance", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabAppearanceApi, Object> request = api ->
                api.update(MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/application/appearance");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/application/appearance",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAppearance.class, "appearance.json")));

        final GitLabAppearance result = call(GitLabAppearanceApi::update);

        assertThat(result).isEqualTo(AppearanceCatalogFixtures.appearance());
        HTTP.verifyRequested(PUT, "/api/v4/application/appearance");
        HTTP.verifyAbsentBody(PUT, "/api/v4/application/appearance");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/application/appearance", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabAppearanceApi, Object> request = GitLabAppearanceApi::update;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/application/appearance");
    }
}
