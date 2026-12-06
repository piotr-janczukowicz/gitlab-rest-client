package io.github.piotr_janczukowicz.gitlab.api.vscode;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabVsCodeApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabVsCodeApi api() {
        return new GitLabVsCodeApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabVsCodeApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getV1Manifest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabApiVsCodeSettingsEntitiesVsCodeManifest.class,
                                "api-vs-code-settings-entities-vs-code-manifest.json")));

        final GitLabApiVsCodeSettingsEntitiesVsCodeManifest result = api().getV1Manifest();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(VsCodeCatalogFixtures.apiVsCodeSettingsEntitiesVsCodeManifest());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/vscode/settings_sync/v1/manifest");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getV1Manifest_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getV1Manifest());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getV1ManifestBySettingsContextHash_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabApiVsCodeSettingsEntitiesVsCodeManifest.class,
                                "api-vs-code-settings-entities-vs-code-manifest.json")));

        final Optional<GitLabApiVsCodeSettingsEntitiesVsCodeManifest> result =
                api().getV1ManifestBySettingsContextHash("settings_context_hash");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(VsCodeCatalogFixtures.apiVsCodeSettingsEntitiesVsCodeManifest());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/vscode/settings_sync/settings_context_hash/v1/manifest");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getV1ManifestBySettingsContextHash_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabApiVsCodeSettingsEntitiesVsCodeManifest> result =
                api().getV1ManifestBySettingsContextHash("settings_context_hash");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getV1ManifestBySettingsContextHash_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabVsCodeApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getV1ManifestBySettingsContextHash(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("settingsContextHash");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getV1Resource_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabApiVsCodeSettingsEntitiesVsCodeSetting.class,
                                "api-vs-code-settings-entities-vs-code-setting.json")));

        final Optional<GitLabApiVsCodeSettingsEntitiesVsCodeSetting> result =
                api().getV1Resource(GitLabVsCodeGetV1ResourceName.SETTINGS, "group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(VsCodeCatalogFixtures.apiVsCodeSettingsEntitiesVsCodeSetting());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/vscode/settings_sync/v1/resource/settings/group%2Fsub%2Fproject");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getV1Resource_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabApiVsCodeSettingsEntitiesVsCodeSetting> result =
                api().getV1Resource(GitLabVsCodeGetV1ResourceName.SETTINGS, "group/sub/project");

        assertThat(result).isEmpty();
    }

    @Test
    void getV1Resource_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitLabApiVsCodeSettingsEntitiesVsCodeSetting> result =
                api().getV1Resource(GitLabVsCodeGetV1ResourceName.SETTINGS, "group/sub/project");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getV1Resource_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabVsCodeApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getV1Resource(GitLabVsCodeGetV1ResourceName.SETTINGS, value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getV1ResourceBySettingsContextHash_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabApiVsCodeSettingsEntitiesVsCodeSetting.class,
                                "api-vs-code-settings-entities-vs-code-setting.json")));

        final Optional<GitLabApiVsCodeSettingsEntitiesVsCodeSetting> result = api().getV1ResourceBySettingsContextHash(
                        "settings_context_hash",
                        GitLabVsCodeGetV1ResourceBySettingsContextHashResourceName.SETTINGS,
                        "group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(VsCodeCatalogFixtures.apiVsCodeSettingsEntitiesVsCodeSetting());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings/group%2Fsub%2Fproject");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getV1ResourceBySettingsContextHash_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabApiVsCodeSettingsEntitiesVsCodeSetting> result = api().getV1ResourceBySettingsContextHash(
                        "settings_context_hash",
                        GitLabVsCodeGetV1ResourceBySettingsContextHashResourceName.SETTINGS,
                        "group/sub/project");

        assertThat(result).isEmpty();
    }

    @Test
    void getV1ResourceBySettingsContextHash_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitLabApiVsCodeSettingsEntitiesVsCodeSetting> result = api().getV1ResourceBySettingsContextHash(
                        "settings_context_hash",
                        GitLabVsCodeGetV1ResourceBySettingsContextHashResourceName.SETTINGS,
                        "group/sub/project");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getV1ResourceBySettingsContextHash_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabVsCodeApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getV1ResourceBySettingsContextHash(
                value, GitLabVsCodeGetV1ResourceBySettingsContextHashResourceName.SETTINGS, "group/sub/project"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("settingsContextHash");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listV1Resource_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabApiVsCodeSettingsEntitiesVsCodeSettingReference.class,
                                        "api-vs-code-settings-entities-vs-code-setting-reference.json")
                                + "]"));

        final List<GitLabApiVsCodeSettingsEntitiesVsCodeSettingReference> result =
                api().listV1Resource(GitLabVsCodeListV1ResourceName.SETTINGS);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .containsExactly(VsCodeCatalogFixtures.apiVsCodeSettingsEntitiesVsCodeSettingReference());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/vscode/settings_sync/v1/resource/settings");
        });
    }

    @Test
    void createV1Resource_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createV1Resource(GitLabVsCodeCreateV1ResourceName.SETTINGS);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/vscode/settings_sync/v1/resource/settings");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createV1Resource_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createV1Resource(GitLabVsCodeCreateV1ResourceName.SETTINGS));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void listV1ResourceBySettingsContextHash_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabApiVsCodeSettingsEntitiesVsCodeSettingReference.class,
                                        "api-vs-code-settings-entities-vs-code-setting-reference.json")
                                + "]"));

        final List<GitLabApiVsCodeSettingsEntitiesVsCodeSettingReference> result =
                api().listV1ResourceBySettingsContextHash(
                                "settings_context_hash",
                                GitLabVsCodeListV1ResourceBySettingsContextHashResourceName.SETTINGS);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .containsExactly(VsCodeCatalogFixtures.apiVsCodeSettingsEntitiesVsCodeSettingReference());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listV1ResourceBySettingsContextHash_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabVsCodeApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listV1ResourceBySettingsContextHash(
                value, GitLabVsCodeListV1ResourceBySettingsContextHashResourceName.SETTINGS));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("settingsContextHash");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createV1ResourceBySettingsContextHash_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createV1ResourceBySettingsContextHash(
                        "settings_context_hash",
                        GitLabVsCodeCreateV1ResourceBySettingsContextHashResourceName.SETTINGS);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/vscode/settings_sync/settings_context_hash/v1/resource/settings");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createV1ResourceBySettingsContextHash_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createV1ResourceBySettingsContextHash(
                        "settings_context_hash",
                        GitLabVsCodeCreateV1ResourceBySettingsContextHashResourceName.SETTINGS));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createV1ResourceBySettingsContextHash_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabVsCodeApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createV1ResourceBySettingsContextHash(
                value, GitLabVsCodeCreateV1ResourceBySettingsContextHashResourceName.SETTINGS));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("settingsContextHash");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteV1Collection_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteV1Collection();

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/vscode/settings_sync/v1/collection");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteV1Collection_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteV1Collection());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void deleteV1CollectionBySettingsContextHash_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteV1CollectionBySettingsContextHash("settings_context_hash");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/vscode/settings_sync/settings_context_hash/v1/collection");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteV1CollectionBySettingsContextHash_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteV1CollectionBySettingsContextHash("settings_context_hash"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteV1CollectionBySettingsContextHash_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabVsCodeApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteV1CollectionBySettingsContextHash(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("settingsContextHash");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
