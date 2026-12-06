package io.github.piotr_janczukowicz.gitlab.api.geo;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGeoNodeStatus;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabGeoApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGeoApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGeoApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabGeoApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabGeoApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void callProxy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/geo/proxy", GitLabApiStubSupport.noContent());

        run(GitLabGeoApi::callProxy);

        HTTP.verifyRequested(GET, "/api/v4/geo/proxy");
        HTTP.verifyAbsentBody(GET, "/api/v4/geo/proxy");
    }

    @Test
    void callProxy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/geo/proxy", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGeoApi> request = GitLabGeoApi::callProxy;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/geo/proxy");
    }

    @Test
    void call_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/geo/retrieve/replicable_name/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.call("replicable_name", 3_000_000_000L));

        HTTP.verifyRequested(GET, "/api/v4/geo/retrieve/replicable_name/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/geo/retrieve/replicable_name/3000000000");
    }

    @Test
    void call_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/geo/retrieve/replicable_name/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGeoApi> request = api -> api.call("replicable_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/geo/retrieve/replicable_name/3000000000");
    }

    @Test
    void getPipelineRefs_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/geo/repositories/gl_repository/pipeline_refs",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabGeoPipelineRefs.class, "geo-pipeline-refs.json")));

        final Optional<GitLabGeoPipelineRefs> result = call(api -> api.getPipelineRefs("gl_repository"));

        assertThat(result).contains(GeoCatalogFixtures.geoPipelineRefs());
        HTTP.verifyRequested(GET, "/api/v4/geo/repositories/gl_repository/pipeline_refs");
        HTTP.verifyAbsentBody(GET, "/api/v4/geo/repositories/gl_repository/pipeline_refs");
    }

    @Test
    void getPipelineRefs_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/geo/repositories/gl_repository/pipeline_refs", GitLabApiStubSupport.notFound());

        final Optional<GitLabGeoPipelineRefs> result = call(api -> api.getPipelineRefs("gl_repository"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/geo/repositories/gl_repository/pipeline_refs");
    }

    @Test
    void createStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/geo/status",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGeoNodeStatus.class, "geo-node-status.json")));

        final GitLabGeoNodeStatus result = call(api -> api.createStatus(GeoCatalogFixtures.geoCreateStatusPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.geoNodeStatus());
        HTTP.verifyRequested(POST, "/api/v4/geo/status");
        HTTP.verifyBody(
                POST, "/api/v4/geo/status", GitLabApiStubSupport.json(GeoCatalogFixtures.geoCreateStatusPayload()));
        HTTP.verifyHeader(POST, "/api/v4/geo/status", "Content-Type", "application/json");
    }

    @Test
    void createStatus_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/geo/status", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGeoApi, Object> request =
                api -> api.createStatus(GeoCatalogFixtures.geoCreateStatusPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/geo/status");
    }

    @Test
    void createStatusWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/geo/status",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGeoNodeStatus.class, "geo-node-status.json")));

        final GitLabGeoNodeStatus result = call(GitLabGeoApi::createStatus);

        assertThat(result).isEqualTo(CommonCatalogFixtures.geoNodeStatus());
        HTTP.verifyRequested(POST, "/api/v4/geo/status");
        HTTP.verifyAbsentBody(POST, "/api/v4/geo/status");
    }

    @Test
    void createStatusWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/geo/status", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGeoApi, Object> request = GitLabGeoApi::createStatus;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/geo/status");
    }

    @Test
    void createFailures_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/geo/failures", GitLabApiStubSupport.noContent());

        run(api -> api.createFailures(GeoCatalogFixtures.geoCreateFailuresPayload()));

        HTTP.verifyRequested(POST, "/api/v4/geo/failures");
        HTTP.verifyBody(
                POST, "/api/v4/geo/failures", GitLabApiStubSupport.json(GeoCatalogFixtures.geoCreateFailuresPayload()));
        HTTP.verifyHeader(POST, "/api/v4/geo/failures", "Content-Type", "application/json");
    }

    @Test
    void createFailures_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/geo/failures", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGeoApi> request =
                api -> api.createFailures(GeoCatalogFixtures.geoCreateFailuresPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/geo/failures");
    }

    @Test
    void infoRefsUploadPack_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/geo/proxy_git_ssh/info_refs_upload_pack", GitLabApiStubSupport.noContent());

        run(api -> api.infoRefsUploadPack(GeoCatalogFixtures.geoInfoRefsUploadPackPayload()));

        HTTP.verifyRequested(POST, "/api/v4/geo/proxy_git_ssh/info_refs_upload_pack");
        HTTP.verifyBody(
                POST,
                "/api/v4/geo/proxy_git_ssh/info_refs_upload_pack",
                GitLabApiStubSupport.json(GeoCatalogFixtures.geoInfoRefsUploadPackPayload()));
        HTTP.verifyHeader(POST, "/api/v4/geo/proxy_git_ssh/info_refs_upload_pack", "Content-Type", "application/json");
    }

    @Test
    void infoRefsUploadPack_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/geo/proxy_git_ssh/info_refs_upload_pack", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGeoApi> request =
                api -> api.infoRefsUploadPack(GeoCatalogFixtures.geoInfoRefsUploadPackPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/geo/proxy_git_ssh/info_refs_upload_pack");
    }

    @Test
    void uploadPack_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/geo/proxy_git_ssh/upload_pack", GitLabApiStubSupport.noContent());

        run(api -> api.uploadPack(GeoCatalogFixtures.geoUploadPackPayload()));

        HTTP.verifyRequested(POST, "/api/v4/geo/proxy_git_ssh/upload_pack");
        HTTP.verifyBody(
                POST,
                "/api/v4/geo/proxy_git_ssh/upload_pack",
                GitLabApiStubSupport.json(GeoCatalogFixtures.geoUploadPackPayload()));
        HTTP.verifyHeader(POST, "/api/v4/geo/proxy_git_ssh/upload_pack", "Content-Type", "application/json");
    }

    @Test
    void uploadPack_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/geo/proxy_git_ssh/upload_pack", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGeoApi> request = api -> api.uploadPack(GeoCatalogFixtures.geoUploadPackPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/geo/proxy_git_ssh/upload_pack");
    }

    @Test
    void infoRefsReceivePack_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/geo/proxy_git_ssh/info_refs_receive_pack", GitLabApiStubSupport.noContent());

        run(api -> api.infoRefsReceivePack(GeoCatalogFixtures.geoInfoRefsReceivePackPayload()));

        HTTP.verifyRequested(POST, "/api/v4/geo/proxy_git_ssh/info_refs_receive_pack");
        HTTP.verifyBody(
                POST,
                "/api/v4/geo/proxy_git_ssh/info_refs_receive_pack",
                GitLabApiStubSupport.json(GeoCatalogFixtures.geoInfoRefsReceivePackPayload()));
        HTTP.verifyHeader(POST, "/api/v4/geo/proxy_git_ssh/info_refs_receive_pack", "Content-Type", "application/json");
    }

    @Test
    void infoRefsReceivePack_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/geo/proxy_git_ssh/info_refs_receive_pack", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGeoApi> request =
                api -> api.infoRefsReceivePack(GeoCatalogFixtures.geoInfoRefsReceivePackPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/geo/proxy_git_ssh/info_refs_receive_pack");
    }

    @Test
    void receivePack_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/geo/proxy_git_ssh/receive_pack", GitLabApiStubSupport.noContent());

        run(api -> api.receivePack(GeoCatalogFixtures.geoReceivePackPayload()));

        HTTP.verifyRequested(POST, "/api/v4/geo/proxy_git_ssh/receive_pack");
        HTTP.verifyBody(
                POST,
                "/api/v4/geo/proxy_git_ssh/receive_pack",
                GitLabApiStubSupport.json(GeoCatalogFixtures.geoReceivePackPayload()));
        HTTP.verifyHeader(POST, "/api/v4/geo/proxy_git_ssh/receive_pack", "Content-Type", "application/json");
    }

    @Test
    void receivePack_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/geo/proxy_git_ssh/receive_pack", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGeoApi> request = api -> api.receivePack(GeoCatalogFixtures.geoReceivePackPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/geo/proxy_git_ssh/receive_pack");
    }

    @Test
    void graphql_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/geo/node_proxy/3000000000/graphql", GitLabApiStubSupport.noContent());

        run(api -> api.graphql(3_000_000_000L));

        HTTP.verifyRequested(POST, "/api/v4/geo/node_proxy/3000000000/graphql");
        HTTP.verifyAbsentBody(POST, "/api/v4/geo/node_proxy/3000000000/graphql");
    }

    @Test
    void graphql_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/geo/node_proxy/3000000000/graphql", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGeoApi> request = api -> api.graphql(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/geo/node_proxy/3000000000/graphql");
    }
}
