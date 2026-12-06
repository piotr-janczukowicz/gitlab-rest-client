package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPersonalAccessToken;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPersonalAccessTokenWithToken;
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
class GitLabPersonalAccessTokensApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabPersonalAccessTokensApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabPersonalAccessTokensApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabPersonalAccessTokensApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabPersonalAccessTokensApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void createUserPersonalAccessToken_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/user/personal_access_tokens",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPersonalAccessTokenWithToken.class, "personal-access-token-with-token.json")));

        final GitLabPersonalAccessTokenWithToken result = call(api -> api.createUserPersonalAccessToken(
                PersonalAccessTokensCatalogFixtures.personalAccessTokenCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.personalAccessTokenWithToken());
        HTTP.verifyRequested(POST, "/api/v4/user/personal_access_tokens");
        HTTP.verifyBody(
                POST,
                "/api/v4/user/personal_access_tokens",
                GitLabApiStubSupport.json(PersonalAccessTokensCatalogFixtures.personalAccessTokenCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/user/personal_access_tokens", "Content-Type", "application/json");
    }

    @Test
    void createUserPersonalAccessToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/user/personal_access_tokens", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabPersonalAccessTokensApi, Object> request = api -> api.createUserPersonalAccessToken(
                PersonalAccessTokensCatalogFixtures.personalAccessTokenCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/user/personal_access_tokens");
    }

    @Test
    void rotateSelf_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/personal_access_tokens/self/rotate",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPersonalAccessTokenWithToken.class, "personal-access-token-with-token.json")));

        final GitLabPersonalAccessTokenWithToken result = call(
                api -> api.rotateSelf(PersonalAccessTokensCatalogFixtures.personalAccessTokensRotateSelfPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.personalAccessTokenWithToken());
        HTTP.verifyRequested(POST, "/api/v4/personal_access_tokens/self/rotate");
        HTTP.verifyBody(
                POST,
                "/api/v4/personal_access_tokens/self/rotate",
                GitLabApiStubSupport.json(PersonalAccessTokensCatalogFixtures.personalAccessTokensRotateSelfPayload()));
        HTTP.verifyHeader(POST, "/api/v4/personal_access_tokens/self/rotate", "Content-Type", "application/json");
    }

    @Test
    void rotateSelf_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/personal_access_tokens/self/rotate", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabPersonalAccessTokensApi, Object> request =
                api -> api.rotateSelf(PersonalAccessTokensCatalogFixtures.personalAccessTokensRotateSelfPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/personal_access_tokens/self/rotate");
    }

    @Test
    void rotateSelfWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/personal_access_tokens/self/rotate",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPersonalAccessTokenWithToken.class, "personal-access-token-with-token.json")));

        final GitLabPersonalAccessTokenWithToken result = call(GitLabPersonalAccessTokensApi::rotateSelf);

        assertThat(result).isEqualTo(CommonCatalogFixtures.personalAccessTokenWithToken());
        HTTP.verifyRequested(POST, "/api/v4/personal_access_tokens/self/rotate");
        HTTP.verifyAbsentBody(POST, "/api/v4/personal_access_tokens/self/rotate");
    }

    @Test
    void rotateSelfWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/personal_access_tokens/self/rotate", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabPersonalAccessTokensApi, Object> request = GitLabPersonalAccessTokensApi::rotateSelf;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/personal_access_tokens/self/rotate");
    }

    @Test
    void getSelf_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/personal_access_tokens/self",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPersonalAccessToken.class, "personal-access-token.json")));

        final GitLabPersonalAccessToken result = call(GitLabPersonalAccessTokensApi::getSelf);

        assertThat(result).isEqualTo(CommonCatalogFixtures.personalAccessToken());
        HTTP.verifyRequested(GET, "/api/v4/personal_access_tokens/self");
        HTTP.verifyAbsentBody(GET, "/api/v4/personal_access_tokens/self");
    }

    @Test
    void getSelf_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/personal_access_tokens/self", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabPersonalAccessTokensApi, Object> request = GitLabPersonalAccessTokensApi::getSelf;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/personal_access_tokens/self");
    }

    @Test
    void deleteSelf_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/personal_access_tokens/self", GitLabApiStubSupport.noContent());

        run(GitLabPersonalAccessTokensApi::deleteSelf);

        HTTP.verifyRequested(DELETE, "/api/v4/personal_access_tokens/self");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/personal_access_tokens/self");
    }

    @Test
    void deleteSelf_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/personal_access_tokens/self", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabPersonalAccessTokensApi> request = GitLabPersonalAccessTokensApi::deleteSelf;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/personal_access_tokens/self");
    }

    @Test
    void getSelfAssociations_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/personal_access_tokens/self/associations",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPersonalAccessTokenAssociations.class, "personal-access-token-associations.json")));

        final GitLabPersonalAccessTokenAssociations result = call(GitLabPersonalAccessTokensApi::getSelfAssociations);

        assertThat(result).isEqualTo(PersonalAccessTokensCatalogFixtures.personalAccessTokenAssociations());
        HTTP.verifyRequested(GET, "/api/v4/personal_access_tokens/self/associations");
        HTTP.verifyNoQueryParam(GET, "/api/v4/personal_access_tokens/self/associations", "min_access_level");
        HTTP.verifyNoQueryParam(GET, "/api/v4/personal_access_tokens/self/associations", "page");
        HTTP.verifyNoQueryParam(GET, "/api/v4/personal_access_tokens/self/associations", "per_page");
        HTTP.verifyAbsentBody(GET, "/api/v4/personal_access_tokens/self/associations");
    }

    @Test
    void getSelfAssociations_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/personal_access_tokens/self/associations", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabPersonalAccessTokensApi, Object> request =
                GitLabPersonalAccessTokensApi::getSelfAssociations;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/personal_access_tokens/self/associations");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/personal_access_tokens",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabPersonalAccessToken.class, "personal-access-token.json")
                                + "]")
                        .header("Link", "<" + base + "/api/v4/personal_access_tokens?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabPersonalAccessToken.class, "personal-access-token.json") + "]"));

        final List<GitLabPersonalAccessToken> items = call(api -> api.list().all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.personalAccessToken(), CommonCatalogFixtures.personalAccessToken());
        HTTP.verifyRequested(GET, "/api/v4/personal_access_tokens", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/personal_access_tokens/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPersonalAccessToken.class, "personal-access-token.json")));

        final Optional<GitLabPersonalAccessToken> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.personalAccessToken());
        HTTP.verifyRequested(GET, "/api/v4/personal_access_tokens/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/personal_access_tokens/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/personal_access_tokens/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabPersonalAccessToken> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/personal_access_tokens/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/personal_access_tokens/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.delete(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/personal_access_tokens/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/personal_access_tokens/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/personal_access_tokens/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabPersonalAccessTokensApi> request = api -> api.delete(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/personal_access_tokens/3000000000");
    }

    @Test
    void rotate_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/personal_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPersonalAccessTokenWithToken.class, "personal-access-token-with-token.json")));

        final GitLabPersonalAccessTokenWithToken result = call(api ->
                api.rotate(3_000_000_000L, PersonalAccessTokensCatalogFixtures.personalAccessTokensRotatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.personalAccessTokenWithToken());
        HTTP.verifyRequested(POST, "/api/v4/personal_access_tokens/3000000000/rotate");
        HTTP.verifyBody(
                POST,
                "/api/v4/personal_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.json(PersonalAccessTokensCatalogFixtures.personalAccessTokensRotatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/personal_access_tokens/3000000000/rotate", "Content-Type", "application/json");
    }

    @Test
    void rotate_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/personal_access_tokens/3000000000/rotate", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabPersonalAccessTokensApi, Object> request = api ->
                api.rotate(3_000_000_000L, PersonalAccessTokensCatalogFixtures.personalAccessTokensRotatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/personal_access_tokens/3000000000/rotate");
    }

    @Test
    void rotateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/personal_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPersonalAccessTokenWithToken.class, "personal-access-token-with-token.json")));

        final GitLabPersonalAccessTokenWithToken result = call(api -> api.rotate(3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.personalAccessTokenWithToken());
        HTTP.verifyRequested(POST, "/api/v4/personal_access_tokens/3000000000/rotate");
        HTTP.verifyAbsentBody(POST, "/api/v4/personal_access_tokens/3000000000/rotate");
    }

    @Test
    void rotateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/personal_access_tokens/3000000000/rotate", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabPersonalAccessTokensApi, Object> request = api -> api.rotate(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/personal_access_tokens/3000000000/rotate");
    }
}
