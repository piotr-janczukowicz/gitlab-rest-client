package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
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
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabInstanceServiceAccountsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabInstanceServiceAccountsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabInstanceServiceAccountsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/service_accounts",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabServiceAccount.class, "service-account.json") + "]")
                        .header("Link", "<" + base + "/api/v4/service_accounts?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabServiceAccount.class, "service-account.json") + "]"));

        final List<GitLabServiceAccount> items = call(api -> api.list().all());

        assertThat(items)
                .containsExactly(
                        ServiceAccountsCatalogFixtures.serviceAccount(),
                        ServiceAccountsCatalogFixtures.serviceAccount());
        HTTP.verifyRequested(GET, "/api/v4/service_accounts", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/service_accounts",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabServiceAccount.class, "service-account.json")));

        final GitLabServiceAccount result =
                call(api -> api.create(ServiceAccountsCatalogFixtures.instanceServiceAccountsCreatePayload()));

        assertThat(result).isEqualTo(ServiceAccountsCatalogFixtures.serviceAccount());
        HTTP.verifyRequested(POST, "/api/v4/service_accounts");
        HTTP.verifyBody(
                POST,
                "/api/v4/service_accounts",
                GitLabApiStubSupport.json(ServiceAccountsCatalogFixtures.instanceServiceAccountsCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/service_accounts", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/service_accounts", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceServiceAccountsApi, Object> request =
                api -> api.create(ServiceAccountsCatalogFixtures.instanceServiceAccountsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/service_accounts");
    }

    @Test
    void createWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/service_accounts",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabServiceAccount.class, "service-account.json")));

        final GitLabServiceAccount result = call(GitLabInstanceServiceAccountsApi::create);

        assertThat(result).isEqualTo(ServiceAccountsCatalogFixtures.serviceAccount());
        HTTP.verifyRequested(POST, "/api/v4/service_accounts");
        HTTP.verifyAbsentBody(POST, "/api/v4/service_accounts");
    }

    @Test
    void createWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/service_accounts", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceServiceAccountsApi, Object> request = GitLabInstanceServiceAccountsApi::create;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/service_accounts");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/service_accounts/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabServiceAccount.class, "service-account.json")));

        final GitLabServiceAccount result = call(api ->
                api.update(3_000_000_000L, ServiceAccountsCatalogFixtures.instanceServiceAccountsUpdatePayload()));

        assertThat(result).isEqualTo(ServiceAccountsCatalogFixtures.serviceAccount());
        HTTP.verifyRequested(PATCH, "/api/v4/service_accounts/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/service_accounts/3000000000",
                GitLabApiStubSupport.json(ServiceAccountsCatalogFixtures.instanceServiceAccountsUpdatePayload()));
        HTTP.verifyHeader(PATCH, "/api/v4/service_accounts/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/api/v4/service_accounts/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceServiceAccountsApi, Object> request = api ->
                api.update(3_000_000_000L, ServiceAccountsCatalogFixtures.instanceServiceAccountsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/service_accounts/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/service_accounts/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabServiceAccount.class, "service-account.json")));

        final GitLabServiceAccount result = call(api -> api.update(3_000_000_000L));

        assertThat(result).isEqualTo(ServiceAccountsCatalogFixtures.serviceAccount());
        HTTP.verifyRequested(PATCH, "/api/v4/service_accounts/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/api/v4/service_accounts/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/api/v4/service_accounts/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceServiceAccountsApi, Object> request = api -> api.update(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/service_accounts/3000000000");
    }
}
