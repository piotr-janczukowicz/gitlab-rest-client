package io.github.piotr_janczukowicz.gitlab.api.keys;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabSshKey;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabKeysetRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageNumberRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabKeysApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabKeysApi api() {
        return new GitLabKeysApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabKeysApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listUsersKeys_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabSshKey.class, "ssh-key.json") + "]"));

        final GitLabPage<GitLabSshKey> page = api().listUsersKeys("user_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.sshKey());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/users/user_id/keys");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listUsersKeys_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabSshKey.class, "ssh-key.json") + "]"));

        final GitLabPage<GitLabSshKey> page = api().listUsersKeys("user_id", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.sshKey());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/users/user_id/keys");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listUsersKeys_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabKeysApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listUsersKeys("user_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listUsersKeys_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabKeysApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listUsersKeys("user_id", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listUsersKeys_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabKeysApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listUsersKeys(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("userId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createUsersKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabSshKey.class, "ssh-key.json")));

        final GitLabSshKey result =
                api().createUsersKey(3_000_000_000L, KeysCatalogFixtures.keysCreateUsersKeyPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.sshKey());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/users/3000000000/keys");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"key\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createUsersKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createUsersKey(3_000_000_000L, KeysCatalogFixtures.keysCreateUsersKeyPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createUsersKey_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabKeysApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createUsersKey(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUsersKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabSshKey.class, "ssh-key.json")));

        final Optional<GitLabSshKey> result = api().getUsersKey(3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.sshKey());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/users/3000000000/keys/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getUsersKey_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabSshKey> result = api().getUsersKey(3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void deleteUsersKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabSshKey.class, "ssh-key.json")));

        final Optional<GitLabSshKey> result = api().deleteUsersKey(3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.sshKey());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/users/3000000000/keys/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteUsersKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteUsersKey(3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void deleteUsersKey_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitLabSshKey> result = api().deleteUsersKey(3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void listUsersGpgKeys_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabGpgKey.class, "gpg-key.json") + "]"));

        final GitLabPage<GitLabGpgKey> page = api().listUsersGpgKeys(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(KeysCatalogFixtures.gpgKey());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/users/3000000000/gpg_keys");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listUsersGpgKeys_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabGpgKey.class, "gpg-key.json") + "]"));

        final GitLabPage<GitLabGpgKey> page = api().listUsersGpgKeys(3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(KeysCatalogFixtures.gpgKey());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/users/3000000000/gpg_keys");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listUsersGpgKeys_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabKeysApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listUsersGpgKeys(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listUsersGpgKeys_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabKeysApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listUsersGpgKeys(3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createUsersGpgKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGpgKey.class, "gpg-key.json")));

        final GitLabGpgKey result =
                api().createUsersGpgKey(3_000_000_000L, KeysCatalogFixtures.keysCreateUsersGpgKeyPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(KeysCatalogFixtures.gpgKey());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/users/3000000000/gpg_keys");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"key\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createUsersGpgKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createUsersGpgKey(3_000_000_000L, KeysCatalogFixtures.keysCreateUsersGpgKeyPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createUsersGpgKey_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabKeysApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createUsersGpgKey(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUsersGpgKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGpgKey.class, "gpg-key.json")));

        final Optional<GitLabGpgKey> result = api().getUsersGpgKey(3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(KeysCatalogFixtures.gpgKey());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/users/3000000000/gpg_keys/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getUsersGpgKey_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabGpgKey> result = api().getUsersGpgKey(3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void deleteUsersGpgKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteUsersGpgKey(3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/users/3000000000/gpg_keys/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteUsersGpgKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteUsersGpgKey(3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void revokeUsersGpgKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().revokeUsersGpgKey(3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/users/3000000000/gpg_keys/3000000000/revoke");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void revokeUsersGpgKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().revokeUsersGpgKey(3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void listUserGpgKeys_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabGpgKey.class, "gpg-key.json") + "]"));

        final GitLabPage<GitLabGpgKey> page = api().listUserGpgKeys();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(KeysCatalogFixtures.gpgKey());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/user/gpg_keys");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listUserGpgKeys_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabGpgKey.class, "gpg-key.json") + "]"));

        final GitLabPage<GitLabGpgKey> page = api().listUserGpgKeys(GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(KeysCatalogFixtures.gpgKey());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/user/gpg_keys");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listUserGpgKeys_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabKeysApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listUserGpgKeys(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listUserGpgKeys_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabKeysApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listUserGpgKeys(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createUserGpgKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGpgKey.class, "gpg-key.json")));

        final GitLabGpgKey result = api().createUserGpgKey(KeysCatalogFixtures.keysCreateUserGpgKeyPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(KeysCatalogFixtures.gpgKey());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/user/gpg_keys");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"key\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createUserGpgKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createUserGpgKey(KeysCatalogFixtures.keysCreateUserGpgKeyPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createUserGpgKey_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabKeysApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createUserGpgKey(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUserGpgKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGpgKey.class, "gpg-key.json")));

        final Optional<GitLabGpgKey> result = api().getUserGpgKey(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(KeysCatalogFixtures.gpgKey());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/user/gpg_keys/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getUserGpgKey_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabGpgKey> result = api().getUserGpgKey(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void deleteUserGpgKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteUserGpgKey(3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("DELETE /api/v4/user/gpg_keys/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteUserGpgKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteUserGpgKey(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void revokeUserGpgKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().revokeUserGpgKey(3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/user/gpg_keys/3000000000/revoke");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void revokeUserGpgKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().revokeUserGpgKey(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getById_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabSshKeyWithUser.class, "ssh-key-with-user.json")));

        final Optional<GitLabSshKeyWithUser> result = api().getById("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(KeysCatalogFixtures.sshKeyWithUser());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/keys/group%2Fsub%2Fproject");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getById_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabSshKeyWithUser> result = api().getById("group/sub/project");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getById_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabKeysApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getById(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabSshKeyWithUser.class, "ssh-key-with-user.json")));

        final GitLabSshKeyWithUser result = api().get(GitLabKeysGetFilter.of("fingerprint"));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(KeysCatalogFixtures.sshKeyWithUser());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/keys");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("fingerprint", "fingerprint");
        });
    }

    @Test
    void get_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().get(GitLabKeysGetFilter.of("fingerprint")));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void get_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabSshKeyWithUser.class, "ssh-key-with-user.json")));

        api().get(KeysCatalogFixtures.keysGetFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("fingerprint", "fingerprint");
    }

    @Test
    void get_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabKeysApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
