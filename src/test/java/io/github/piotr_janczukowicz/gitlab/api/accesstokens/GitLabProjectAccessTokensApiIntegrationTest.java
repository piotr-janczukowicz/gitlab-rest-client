package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabResourceAccessToken;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectAccessTokensApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectAccessTokensApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectAccessTokensApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectAccessTokensApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectAccessTokensApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void rotateSelf_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/self/rotate",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabResourceAccessTokenWithToken.class, "resource-access-token-with-token.json")));

        final GitLabResourceAccessTokenWithToken result = call(api -> api.rotateSelf(
                "group/sub/project", AccessTokensCatalogFixtures.projectAccessTokensRotateSelfPayload()));

        assertThat(result).isEqualTo(AccessTokensCatalogFixtures.resourceAccessTokenWithToken());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/self/rotate");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/self/rotate",
                GitLabApiStubSupport.json(AccessTokensCatalogFixtures.projectAccessTokensRotateSelfPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/self/rotate",
                "Content-Type",
                "application/json");
    }

    @Test
    void rotateSelf_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/self/rotate",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectAccessTokensApi, Object> request = api ->
                api.rotateSelf("group/sub/project", AccessTokensCatalogFixtures.projectAccessTokensRotateSelfPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/self/rotate");
    }

    @Test
    void rotateSelfWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/self/rotate",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabResourceAccessTokenWithToken.class, "resource-access-token-with-token.json")));

        final GitLabResourceAccessTokenWithToken result = call(api -> api.rotateSelf("group/sub/project"));

        assertThat(result).isEqualTo(AccessTokensCatalogFixtures.resourceAccessTokenWithToken());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/self/rotate");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/self/rotate");
    }

    @Test
    void rotateSelfWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/self/rotate",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectAccessTokensApi, Object> request = api -> api.rotateSelf("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/self/rotate");
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabResourceAccessToken.class, "resource-access-token.json") + "]"));

        final List<GitLabResourceAccessToken> result = call(api -> api.list("group/sub/project"));

        assertThat(result).containsExactly(CommonCatalogFixtures.resourceAccessToken());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens", "revoked");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens", "state");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens", "created_before");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens", "created_after");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens", "last_used_before");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens", "last_used_after");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens", "expires_before");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens", "expires_after");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens", "search");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens", "sort");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabResourceAccessTokenWithToken.class, "resource-access-token-with-token.json")));

        final GitLabResourceAccessTokenWithToken result = call(
                api -> api.create("group/sub/project", AccessTokensCatalogFixtures.projectAccessTokensCreatePayload()));

        assertThat(result).isEqualTo(AccessTokensCatalogFixtures.resourceAccessTokenWithToken());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens",
                GitLabApiStubSupport.json(AccessTokensCatalogFixtures.projectAccessTokensCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectAccessTokensApi, Object> request =
                api -> api.create("group/sub/project", AccessTokensCatalogFixtures.projectAccessTokensCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabResourceAccessToken.class, "resource-access-token.json")));

        final Optional<GitLabResourceAccessToken> result = call(api -> api.get("group/sub/project", "token_id"));

        assertThat(result).contains(CommonCatalogFixtures.resourceAccessToken());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id", GitLabApiStubSupport.notFound());

        final Optional<GitLabResourceAccessToken> result = call(api -> api.get("group/sub/project", "token_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", "token_id"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectAccessTokensApi> request = api -> api.delete("group/sub/project", "token_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id");
    }

    @Test
    void rotate_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id/rotate",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabResourceAccessTokenWithToken.class, "resource-access-token-with-token.json")));

        final GitLabResourceAccessTokenWithToken result = call(api -> api.rotate(
                "group/sub/project", "token_id", AccessTokensCatalogFixtures.projectAccessTokensRotatePayload()));

        assertThat(result).isEqualTo(AccessTokensCatalogFixtures.resourceAccessTokenWithToken());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id/rotate");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id/rotate",
                GitLabApiStubSupport.json(AccessTokensCatalogFixtures.projectAccessTokensRotatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id/rotate",
                "Content-Type",
                "application/json");
    }

    @Test
    void rotate_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id/rotate",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectAccessTokensApi, Object> request = api -> api.rotate(
                "group/sub/project", "token_id", AccessTokensCatalogFixtures.projectAccessTokensRotatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id/rotate");
    }

    @Test
    void rotateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id/rotate",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabResourceAccessTokenWithToken.class, "resource-access-token-with-token.json")));

        final GitLabResourceAccessTokenWithToken result = call(api -> api.rotate("group/sub/project", "token_id"));

        assertThat(result).isEqualTo(AccessTokensCatalogFixtures.resourceAccessTokenWithToken());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id/rotate");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id/rotate");
    }

    @Test
    void rotateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id/rotate",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectAccessTokensApi, Object> request =
                api -> api.rotate("group/sub/project", "token_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/access_tokens/token_id/rotate");
    }
}
