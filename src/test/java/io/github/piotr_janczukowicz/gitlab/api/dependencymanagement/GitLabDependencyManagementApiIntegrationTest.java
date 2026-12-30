package io.github.piotr_janczukowicz.gitlab.api.dependencymanagement;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDependencyListExport;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@IntegrationTest
class GitLabDependencyManagementApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabDependencyManagementApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabDependencyManagementApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabDependencyManagementApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabDependencyManagementApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/dependency_list_exports/export_id",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDependencyListExport.class, "dependency-list-export.json")));

        final Optional<GitLabDependencyListExport> result = call(api -> api.get("export_id"));

        assertThat(result).contains(CommonCatalogFixtures.dependencyListExport());
        HTTP.verifyRequested(GET, "/api/v4/dependency_list_exports/export_id");
        HTTP.verifyAbsentBody(GET, "/api/v4/dependency_list_exports/export_id");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/dependency_list_exports/export_id", GitLabApiStubSupport.notFound());

        final Optional<GitLabDependencyListExport> result = call(api -> api.get("export_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/dependency_list_exports/export_id");
    }

    @Test
    void getDownload_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/dependency_list_exports/export_id/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getDownload("export_id", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/dependency_list_exports/export_id/download");
        HTTP.verifyAbsentBody(GET, "/api/v4/dependency_list_exports/export_id/download");
        HTTP.verifyHeader(
                GET,
                "/api/v4/dependency_list_exports/export_id/download",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getDownload_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/dependency_list_exports/export_id/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getDownload("export_id", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/occurrences/vulnerabilities",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabDependencyVulnerabilities.class, "dependency-vulnerabilities.json")
                        + "]"));

        final List<GitLabDependencyVulnerabilities> result =
                call(api -> api.list(GitLabDependencyManagementListFilter.of("id")));

        assertThat(result).containsExactly(DependencyManagementCatalogFixtures.dependencyVulnerabilities());
        HTTP.verifyRequested(GET, "/api/v4/occurrences/vulnerabilities");
        HTTP.verifyQueryParam(GET, "/api/v4/occurrences/vulnerabilities", "id", "id");
        HTTP.verifyAbsentBody(GET, "/api/v4/occurrences/vulnerabilities");
    }
}
