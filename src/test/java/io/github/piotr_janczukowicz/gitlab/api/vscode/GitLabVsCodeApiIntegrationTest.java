package io.github.piotr_janczukowicz.gitlab.api.vscode;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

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
class GitLabVsCodeApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabVsCodeApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabVsCodeApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabVsCodeApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabVsCodeApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void getV1Manifest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/vscode/settings_sync/v1/manifest",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabApiVsCodeSettingsEntitiesVsCodeManifest.class,
                        "api-vs-code-settings-entities-vs-code-manifest.json")));

        final GitLabApiVsCodeSettingsEntitiesVsCodeManifest result = call(GitLabVsCodeApi::getV1Manifest);

        assertThat(result).isEqualTo(VsCodeCatalogFixtures.apiVsCodeSettingsEntitiesVsCodeManifest());
        HTTP.verifyRequested(GET, "/api/v4/vscode/settings_sync/v1/manifest");
        HTTP.verifyAbsentBody(GET, "/api/v4/vscode/settings_sync/v1/manifest");
    }

    @Test
    void getV1Manifest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/vscode/settings_sync/v1/manifest", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabVsCodeApi, Object> request = GitLabVsCodeApi::getV1Manifest;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/vscode/settings_sync/v1/manifest");
    }

    @Test
    void getV1ManifestBySettingsContextHash_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/vscode/settings_sync/settings_context_hash/v1/manifest",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabApiVsCodeSettingsEntitiesVsCodeManifest.class,
                        "api-vs-code-settings-entities-vs-code-manifest.json")));

        final Optional<GitLabApiVsCodeSettingsEntitiesVsCodeManifest> result =
                call(api -> api.getV1ManifestBySettingsContextHash("settings_context_hash"));

        assertThat(result).contains(VsCodeCatalogFixtures.apiVsCodeSettingsEntitiesVsCodeManifest());
        HTTP.verifyRequested(GET, "/api/v4/vscode/settings_sync/settings_context_hash/v1/manifest");
        HTTP.verifyAbsentBody(GET, "/api/v4/vscode/settings_sync/settings_context_hash/v1/manifest");
    }

    @Test
    void getV1ManifestBySettingsContextHash_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET, "/api/v4/vscode/settings_sync/settings_context_hash/v1/manifest", GitLabApiStubSupport.notFound());

        final Optional<GitLabApiVsCodeSettingsEntitiesVsCodeManifest> result =
                call(api -> api.getV1ManifestBySettingsContextHash("settings_context_hash"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/vscode/settings_sync/settings_context_hash/v1/manifest");
    }

    @Test
    void getV1Resource_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/vscode/settings_sync/v1/resource/settings/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabApiVsCodeSettingsEntitiesVsCodeSetting.class,
                        "api-vs-code-settings-entities-vs-code-setting.json")));

        final Optional<GitLabApiVsCodeSettingsEntitiesVsCodeSetting> result =
                call(api -> api.getV1Resource(GitLabVsCodeGetV1ResourceName.SETTINGS, "group/sub/project"));

        assertThat(result).contains(VsCodeCatalogFixtures.apiVsCodeSettingsEntitiesVsCodeSetting());
        HTTP.verifyRequested(GET, "/api/v4/vscode/settings_sync/v1/resource/settings/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(GET, "/api/v4/vscode/settings_sync/v1/resource/settings/group%2Fsub%2Fproject");
    }

    @Test
    void getV1Resource_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/vscode/settings_sync/v1/resource/settings/group%2Fsub%2Fproject",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabApiVsCodeSettingsEntitiesVsCodeSetting> result =
                call(api -> api.getV1Resource(GitLabVsCodeGetV1ResourceName.SETTINGS, "group/sub/project"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/vscode/settings_sync/v1/resource/settings/group%2Fsub%2Fproject");
    }

    @Test
    void getV1Resource_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/vscode/settings_sync/v1/resource/settings/group%2Fsub%2Fproject",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabApiVsCodeSettingsEntitiesVsCodeSetting> result =
                call(api -> api.getV1Resource(GitLabVsCodeGetV1ResourceName.SETTINGS, "group/sub/project"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/vscode/settings_sync/v1/resource/settings/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(GET, "/api/v4/vscode/settings_sync/v1/resource/settings/group%2Fsub%2Fproject");
    }

    @Test
    void getV1ResourceBySettingsContextHash_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabApiVsCodeSettingsEntitiesVsCodeSetting.class,
                        "api-vs-code-settings-entities-vs-code-setting.json")));

        final Optional<GitLabApiVsCodeSettingsEntitiesVsCodeSetting> result =
                call(api -> api.getV1ResourceBySettingsContextHash(
                        "settings_context_hash",
                        GitLabVsCodeGetV1ResourceBySettingsContextHashResourceName.SETTINGS,
                        "group/sub/project"));

        assertThat(result).contains(VsCodeCatalogFixtures.apiVsCodeSettingsEntitiesVsCodeSetting());
        HTTP.verifyRequested(
                GET, "/api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings/group%2Fsub%2Fproject");
    }

    @Test
    void getV1ResourceBySettingsContextHash_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings/group%2Fsub%2Fproject",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabApiVsCodeSettingsEntitiesVsCodeSetting> result =
                call(api -> api.getV1ResourceBySettingsContextHash(
                        "settings_context_hash",
                        GitLabVsCodeGetV1ResourceBySettingsContextHashResourceName.SETTINGS,
                        "group/sub/project"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings/group%2Fsub%2Fproject");
    }

    @Test
    void getV1ResourceBySettingsContextHash_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings/group%2Fsub%2Fproject",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabApiVsCodeSettingsEntitiesVsCodeSetting> result =
                call(api -> api.getV1ResourceBySettingsContextHash(
                        "settings_context_hash",
                        GitLabVsCodeGetV1ResourceBySettingsContextHashResourceName.SETTINGS,
                        "group/sub/project"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings/group%2Fsub%2Fproject");
    }

    @Test
    void listV1Resource_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/vscode/settings_sync/v1/resource/settings",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabApiVsCodeSettingsEntitiesVsCodeSettingReference.class,
                                "api-vs-code-settings-entities-vs-code-setting-reference.json")
                        + "]"));

        final List<GitLabApiVsCodeSettingsEntitiesVsCodeSettingReference> result =
                call(api -> api.listV1Resource(GitLabVsCodeListV1ResourceName.SETTINGS));

        assertThat(result).containsExactly(VsCodeCatalogFixtures.apiVsCodeSettingsEntitiesVsCodeSettingReference());
        HTTP.verifyRequested(GET, "/api/v4/vscode/settings_sync/v1/resource/settings");
        HTTP.verifyAbsentBody(GET, "/api/v4/vscode/settings_sync/v1/resource/settings");
    }

    @Test
    void createV1Resource_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/vscode/settings_sync/v1/resource/settings", GitLabApiStubSupport.noContent());

        run(api -> api.createV1Resource(GitLabVsCodeCreateV1ResourceName.SETTINGS));

        HTTP.verifyRequested(POST, "/api/v4/vscode/settings_sync/v1/resource/settings");
        HTTP.verifyAbsentBody(POST, "/api/v4/vscode/settings_sync/v1/resource/settings");
    }

    @Test
    void createV1Resource_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/vscode/settings_sync/v1/resource/settings", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabVsCodeApi> request =
                api -> api.createV1Resource(GitLabVsCodeCreateV1ResourceName.SETTINGS);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/vscode/settings_sync/v1/resource/settings");
    }

    @Test
    void listV1ResourceBySettingsContextHash_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabApiVsCodeSettingsEntitiesVsCodeSettingReference.class,
                                "api-vs-code-settings-entities-vs-code-setting-reference.json")
                        + "]"));

        final List<GitLabApiVsCodeSettingsEntitiesVsCodeSettingReference> result =
                call(api -> api.listV1ResourceBySettingsContextHash(
                        "settings_context_hash", GitLabVsCodeListV1ResourceBySettingsContextHashResourceName.SETTINGS));

        assertThat(result).containsExactly(VsCodeCatalogFixtures.apiVsCodeSettingsEntitiesVsCodeSettingReference());
        HTTP.verifyRequested(GET, "/api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings");
        HTTP.verifyAbsentBody(GET, "/api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings");
    }

    @Test
    void createV1ResourceBySettingsContextHash_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings",
                GitLabApiStubSupport.noContent());

        run(api -> api.createV1ResourceBySettingsContextHash(
                "settings_context_hash", GitLabVsCodeCreateV1ResourceBySettingsContextHashResourceName.SETTINGS));

        HTTP.verifyRequested(POST, "/api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings");
        HTTP.verifyAbsentBody(POST, "/api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings");
    }

    @Test
    void createV1ResourceBySettingsContextHash_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabVsCodeApi> request = api -> api.createV1ResourceBySettingsContextHash(
                "settings_context_hash", GitLabVsCodeCreateV1ResourceBySettingsContextHashResourceName.SETTINGS);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings");
    }

    @Test
    void deleteV1Collection_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/vscode/settings_sync/v1/collection", GitLabApiStubSupport.noContent());

        run(GitLabVsCodeApi::deleteV1Collection);

        HTTP.verifyRequested(DELETE, "/api/v4/vscode/settings_sync/v1/collection");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/vscode/settings_sync/v1/collection");
    }

    @Test
    void deleteV1Collection_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/vscode/settings_sync/v1/collection", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabVsCodeApi> request = GitLabVsCodeApi::deleteV1Collection;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/vscode/settings_sync/v1/collection");
    }

    @Test
    void deleteV1CollectionBySettingsContextHash_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/vscode/settings_sync/settings_context_hash/v1/collection",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteV1CollectionBySettingsContextHash("settings_context_hash"));

        HTTP.verifyRequested(DELETE, "/api/v4/vscode/settings_sync/settings_context_hash/v1/collection");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/vscode/settings_sync/settings_context_hash/v1/collection");
    }

    @Test
    void deleteV1CollectionBySettingsContextHash_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/vscode/settings_sync/settings_context_hash/v1/collection",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabVsCodeApi> request =
                api -> api.deleteV1CollectionBySettingsContextHash("settings_context_hash");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/vscode/settings_sync/settings_context_hash/v1/collection");
    }
}
