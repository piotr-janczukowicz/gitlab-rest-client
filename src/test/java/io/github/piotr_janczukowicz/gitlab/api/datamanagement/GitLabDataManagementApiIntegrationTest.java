package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabDataManagementApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabDataManagementApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabDataManagementApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/admin/data_management/model_name/record_identifier",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAdminModel.class, "admin-model.json")));

        final Optional<GitLabAdminModel> result = call(api -> api.get("model_name", "record_identifier"));

        assertThat(result).contains(DataManagementCatalogFixtures.adminModel());
        HTTP.verifyRequested(GET, "/api/v4/admin/data_management/model_name/record_identifier");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin/data_management/model_name/record_identifier");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/admin/data_management/model_name/record_identifier", GitLabApiStubSupport.notFound());

        final Optional<GitLabAdminModel> result = call(api -> api.get("model_name", "record_identifier"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/admin/data_management/model_name/record_identifier");
    }

    @Test
    void checksumByRecordIdentifier_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/data_management/model_name/3000000000/checksum",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAdminModel.class, "admin-model.json")));

        final GitLabAdminModel result = call(api -> api.checksumByRecordIdentifier("model_name", 3_000_000_000L));

        assertThat(result).isEqualTo(DataManagementCatalogFixtures.adminModel());
        HTTP.verifyRequested(PUT, "/api/v4/admin/data_management/model_name/3000000000/checksum");
        HTTP.verifyAbsentBody(PUT, "/api/v4/admin/data_management/model_name/3000000000/checksum");
    }

    @Test
    void checksumByRecordIdentifier_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/admin/data_management/model_name/3000000000/checksum", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabDataManagementApi, Object> request =
                api -> api.checksumByRecordIdentifier("model_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/data_management/model_name/3000000000/checksum");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/admin/data_management/model_name",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabAdminModel.class, "admin-model.json") + "]")
                        .header("Link", "<" + base + "/api/v4/admin/data_management/model_name?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabAdminModel.class, "admin-model.json") + "]"));

        final List<GitLabAdminModel> items = call(api -> api.list("model_name").all());

        assertThat(items)
                .containsExactly(
                        DataManagementCatalogFixtures.adminModel(), DataManagementCatalogFixtures.adminModel());
        HTTP.verifyRequested(GET, "/api/v4/admin/data_management/model_name", 2);
    }

    @Test
    void checksum_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/data_management/model_name/checksum",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAdminModel.class, "admin-model.json")));

        final GitLabAdminModel result =
                call(api -> api.checksum("model_name", DataManagementCatalogFixtures.dataManagementChecksumPayload()));

        assertThat(result).isEqualTo(DataManagementCatalogFixtures.adminModel());
        HTTP.verifyRequested(PUT, "/api/v4/admin/data_management/model_name/checksum");
        HTTP.verifyBody(
                PUT,
                "/api/v4/admin/data_management/model_name/checksum",
                GitLabApiStubSupport.json(DataManagementCatalogFixtures.dataManagementChecksumPayload()));
        HTTP.verifyHeader(PUT, "/api/v4/admin/data_management/model_name/checksum", "Content-Type", "application/json");
    }

    @Test
    void checksum_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/admin/data_management/model_name/checksum", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabDataManagementApi, Object> request =
                api -> api.checksum("model_name", DataManagementCatalogFixtures.dataManagementChecksumPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/data_management/model_name/checksum");
    }

    @Test
    void checksumWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/data_management/model_name/checksum",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAdminModel.class, "admin-model.json")));

        final GitLabAdminModel result = call(api -> api.checksum("model_name"));

        assertThat(result).isEqualTo(DataManagementCatalogFixtures.adminModel());
        HTTP.verifyRequested(PUT, "/api/v4/admin/data_management/model_name/checksum");
        HTTP.verifyAbsentBody(PUT, "/api/v4/admin/data_management/model_name/checksum");
    }

    @Test
    void checksumWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/admin/data_management/model_name/checksum", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabDataManagementApi, Object> request = api -> api.checksum("model_name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/data_management/model_name/checksum");
    }
}
