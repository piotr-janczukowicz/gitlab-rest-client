package io.github.piotr_janczukowicz.gitlab.api.license;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicSuccess;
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
class GitLabLicenseApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabLicenseApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabLicenseApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabLicenseApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabLicenseApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/license",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabInstanceLicenseWithActiveUsers.class, "instance-license-with-active-users.json")));

        final GitLabInstanceLicenseWithActiveUsers result = call(GitLabLicenseApi::get);

        assertThat(result).isEqualTo(LicenseCatalogFixtures.instanceLicenseWithActiveUsers());
        HTTP.verifyRequested(GET, "/api/v4/license");
        HTTP.verifyAbsentBody(GET, "/api/v4/license");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/license", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabLicenseApi, Object> request = GitLabLicenseApi::get;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/license");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/license",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabInstanceLicenseWithActiveUsers.class, "instance-license-with-active-users.json")));

        final GitLabInstanceLicenseWithActiveUsers result =
                call(api -> api.create(LicenseCatalogFixtures.licenseCreatePayload()));

        assertThat(result).isEqualTo(LicenseCatalogFixtures.instanceLicenseWithActiveUsers());
        HTTP.verifyRequested(POST, "/api/v4/license");
        HTTP.verifyBody(
                POST, "/api/v4/license", GitLabApiStubSupport.json(LicenseCatalogFixtures.licenseCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/license", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/license", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabLicenseApi, Object> request =
                api -> api.create(LicenseCatalogFixtures.licenseCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/license");
    }

    @Test
    void callUsageExport_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/license/usage_export", GitLabApiStubSupport.noContent());

        run(GitLabLicenseApi::callUsageExport);

        HTTP.verifyRequested(GET, "/api/v4/license/usage_export");
        HTTP.verifyAbsentBody(GET, "/api/v4/license/usage_export");
    }

    @Test
    void callUsageExport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/license/usage_export", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabLicenseApi> request = GitLabLicenseApi::callUsageExport;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/license/usage_export");
    }

    @Test
    void getById_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/license/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabInstanceLicenseWithActiveUsers.class, "instance-license-with-active-users.json")));

        final Optional<GitLabInstanceLicenseWithActiveUsers> result = call(api -> api.getById(3_000_000_000L));

        assertThat(result).contains(LicenseCatalogFixtures.instanceLicenseWithActiveUsers());
        HTTP.verifyRequested(GET, "/api/v4/license/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/license/3000000000");
    }

    @Test
    void getById_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/license/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabInstanceLicenseWithActiveUsers> result = call(api -> api.getById(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/license/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/license/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.delete(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/license/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/license/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/license/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabLicenseApi> request = api -> api.delete(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/license/3000000000");
    }

    @Test
    void updateRefreshBillableUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/license/3000000000/refresh_billable_users",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBasicSuccess.class, "basic-success.json")));

        final GitLabBasicSuccess result = call(api -> api.updateRefreshBillableUser(3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.basicSuccess());
        HTTP.verifyRequested(PUT, "/api/v4/license/3000000000/refresh_billable_users");
        HTTP.verifyAbsentBody(PUT, "/api/v4/license/3000000000/refresh_billable_users");
    }

    @Test
    void updateRefreshBillableUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/license/3000000000/refresh_billable_users", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabLicenseApi, Object> request = api -> api.updateRefreshBillableUser(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/license/3000000000/refresh_billable_users");
    }

    @Test
    void listLicenses_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/licenses",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabInstanceLicense.class, "instance-license.json") + "]"));

        final List<GitLabInstanceLicense> result = call(GitLabLicenseApi::listLicenses);

        assertThat(result).containsExactly(LicenseCatalogFixtures.instanceLicense());
        HTTP.verifyRequested(GET, "/api/v4/licenses");
        HTTP.verifyAbsentBody(GET, "/api/v4/licenses");
    }
}
