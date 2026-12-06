package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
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
class GitLabProjectServiceAccountsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectServiceAccountsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectServiceAccountsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectServiceAccountsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectServiceAccountsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabServiceAccount.class, "service-account.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/service_accounts?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabServiceAccount.class, "service-account.json") + "]"));

        final List<GitLabServiceAccount> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        ServiceAccountsCatalogFixtures.serviceAccount(),
                        ServiceAccountsCatalogFixtures.serviceAccount());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabServiceAccount.class, "service-account.json")));

        final GitLabServiceAccount result = call(api ->
                api.create("group/sub/project", ServiceAccountsCatalogFixtures.projectServiceAccountsCreatePayload()));

        assertThat(result).isEqualTo(ServiceAccountsCatalogFixtures.serviceAccount());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts",
                GitLabApiStubSupport.json(ServiceAccountsCatalogFixtures.projectServiceAccountsCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectServiceAccountsApi, Object> request = api ->
                api.create("group/sub/project", ServiceAccountsCatalogFixtures.projectServiceAccountsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts");
    }

    @Test
    void createWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabServiceAccount.class, "service-account.json")));

        final GitLabServiceAccount result = call(api -> api.create("group/sub/project"));

        assertThat(result).isEqualTo(ServiceAccountsCatalogFixtures.serviceAccount());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts");
    }

    @Test
    void createWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectServiceAccountsApi, Object> request = api -> api.create("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabServiceAccount.class, "service-account.json")));

        final Optional<GitLabServiceAccount> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(ServiceAccountsCatalogFixtures.serviceAccount());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabServiceAccount> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabServiceAccount.class, "service-account.json")));

        final GitLabServiceAccount result = call(api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                ServiceAccountsCatalogFixtures.projectServiceAccountsUpdatePayload()));

        assertThat(result).isEqualTo(ServiceAccountsCatalogFixtures.serviceAccount());
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000",
                GitLabApiStubSupport.json(ServiceAccountsCatalogFixtures.projectServiceAccountsUpdatePayload()));
        HTTP.verifyHeader(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectServiceAccountsApi, Object> request = api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                ServiceAccountsCatalogFixtures.projectServiceAccountsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabServiceAccount.class, "service-account.json")));

        final GitLabServiceAccount result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(ServiceAccountsCatalogFixtures.serviceAccount());
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectServiceAccountsApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000", "hard_delete");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectServiceAccountsApi> request =
                api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000");
    }

    @Test
    void listPersonalAccessTokens_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabPersonalAccessToken.class, "personal-access-token.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabPersonalAccessToken.class, "personal-access-token.json") + "]"));

        final List<GitLabPersonalAccessToken> items =
                call(api -> api.listPersonalAccessTokens("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.personalAccessToken(), CommonCatalogFixtures.personalAccessToken());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens", 2);
    }

    @Test
    void createPersonalAccessToken_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPersonalAccessTokenWithToken.class, "personal-access-token-with-token.json")));

        final GitLabPersonalAccessTokenWithToken result = call(api -> api.createPersonalAccessToken(
                "group/sub/project",
                3_000_000_000L,
                ServiceAccountsCatalogFixtures.projectServiceAccountsCreatePersonalAccessTokenPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.personalAccessTokenWithToken());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens",
                GitLabApiStubSupport.json(
                        ServiceAccountsCatalogFixtures.projectServiceAccountsCreatePersonalAccessTokenPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens",
                "Content-Type",
                "application/json");
    }

    @Test
    void createPersonalAccessToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectServiceAccountsApi, Object> request = api -> api.createPersonalAccessToken(
                "group/sub/project",
                3_000_000_000L,
                ServiceAccountsCatalogFixtures.projectServiceAccountsCreatePersonalAccessTokenPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens");
    }

    @Test
    void deletePersonalAccessToken_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deletePersonalAccessToken("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens/3000000000");
    }

    @Test
    void deletePersonalAccessToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectServiceAccountsApi> request =
                api -> api.deletePersonalAccessToken("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens/3000000000");
    }

    @Test
    void rotatePersonalAccessToken_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPersonalAccessTokenWithToken.class, "personal-access-token-with-token.json")));

        final GitLabPersonalAccessTokenWithToken result = call(api -> api.rotatePersonalAccessToken(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                ServiceAccountsCatalogFixtures.projectServiceAccountsRotatePersonalAccessTokenPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.personalAccessTokenWithToken());
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens/3000000000/rotate");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.json(
                        ServiceAccountsCatalogFixtures.projectServiceAccountsRotatePersonalAccessTokenPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens/3000000000/rotate",
                "Content-Type",
                "application/json");
    }

    @Test
    void rotatePersonalAccessToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectServiceAccountsApi, Object> request = api -> api.rotatePersonalAccessToken(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                ServiceAccountsCatalogFixtures.projectServiceAccountsRotatePersonalAccessTokenPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens/3000000000/rotate");
    }

    @Test
    void rotatePersonalAccessTokenWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPersonalAccessTokenWithToken.class, "personal-access-token-with-token.json")));

        final GitLabPersonalAccessTokenWithToken result =
                call(api -> api.rotatePersonalAccessToken("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.personalAccessTokenWithToken());
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens/3000000000/rotate");
        HTTP.verifyAbsentBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens/3000000000/rotate");
    }

    @Test
    void rotatePersonalAccessTokenWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectServiceAccountsApi, Object> request =
                api -> api.rotatePersonalAccessToken("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/service_accounts/3000000000/personal_access_tokens/3000000000/rotate");
    }
}
