package io.github.piotr_janczukowicz.gitlab.api.keys;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabSshKey;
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
class GitLabKeysApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabKeysApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabKeysApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabKeysApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabKeysApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listUsersKeys_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/users/user_id/keys",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabSshKey.class, "ssh-key.json") + "]")
                        .header("Link", "<" + base + "/api/v4/users/user_id/keys?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabSshKey.class, "ssh-key.json") + "]"));

        final List<GitLabSshKey> items =
                call(api -> api.listUsersKeys("user_id").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.sshKey(), CommonCatalogFixtures.sshKey());
        HTTP.verifyRequested(GET, "/api/v4/users/user_id/keys", 2);
    }

    @Test
    void createUsersKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/users/3000000000/keys",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabSshKey.class, "ssh-key.json")));

        final GitLabSshKey result =
                call(api -> api.createUsersKey(3_000_000_000L, KeysCatalogFixtures.keysCreateUsersKeyPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.sshKey());
        HTTP.verifyRequested(POST, "/api/v4/users/3000000000/keys");
        HTTP.verifyBody(
                POST,
                "/api/v4/users/3000000000/keys",
                GitLabApiStubSupport.json(KeysCatalogFixtures.keysCreateUsersKeyPayload()));
        HTTP.verifyHeader(POST, "/api/v4/users/3000000000/keys", "Content-Type", "application/json");
    }

    @Test
    void createUsersKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/users/3000000000/keys", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabKeysApi, Object> request =
                api -> api.createUsersKey(3_000_000_000L, KeysCatalogFixtures.keysCreateUsersKeyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/users/3000000000/keys");
    }

    @Test
    void getUsersKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/users/3000000000/keys/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabSshKey.class, "ssh-key.json")));

        final Optional<GitLabSshKey> result = call(api -> api.getUsersKey(3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.sshKey());
        HTTP.verifyRequested(GET, "/api/v4/users/3000000000/keys/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/users/3000000000/keys/3000000000");
    }

    @Test
    void getUsersKey_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/users/3000000000/keys/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabSshKey> result = call(api -> api.getUsersKey(3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/users/3000000000/keys/3000000000");
    }

    @Test
    void deleteUsersKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/users/3000000000/keys/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabSshKey.class, "ssh-key.json")));

        final Optional<GitLabSshKey> result = call(api -> api.deleteUsersKey(3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.sshKey());
        HTTP.verifyRequested(DELETE, "/api/v4/users/3000000000/keys/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/users/3000000000/keys/3000000000");
    }

    @Test
    void deleteUsersKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/users/3000000000/keys/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabKeysApi, Object> request = api -> api.deleteUsersKey(3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/users/3000000000/keys/3000000000");
    }

    @Test
    void deleteUsersKey_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/users/3000000000/keys/3000000000", GitLabApiStubSupport.noContent());

        final Optional<GitLabSshKey> result = call(api -> api.deleteUsersKey(3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/users/3000000000/keys/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/users/3000000000/keys/3000000000");
    }

    @Test
    void listUsersGpgKeys_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/users/3000000000/gpg_keys",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGpgKey.class, "gpg-key.json") + "]")
                        .header("Link", "<" + base + "/api/v4/users/3000000000/gpg_keys?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGpgKey.class, "gpg-key.json") + "]"));

        final List<GitLabGpgKey> items =
                call(api -> api.listUsersGpgKeys(3_000_000_000L).all());

        assertThat(items).containsExactly(KeysCatalogFixtures.gpgKey(), KeysCatalogFixtures.gpgKey());
        HTTP.verifyRequested(GET, "/api/v4/users/3000000000/gpg_keys", 2);
    }

    @Test
    void createUsersGpgKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/users/3000000000/gpg_keys",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGpgKey.class, "gpg-key.json")));

        final GitLabGpgKey result =
                call(api -> api.createUsersGpgKey(3_000_000_000L, KeysCatalogFixtures.keysCreateUsersGpgKeyPayload()));

        assertThat(result).isEqualTo(KeysCatalogFixtures.gpgKey());
        HTTP.verifyRequested(POST, "/api/v4/users/3000000000/gpg_keys");
        HTTP.verifyBody(
                POST,
                "/api/v4/users/3000000000/gpg_keys",
                GitLabApiStubSupport.json(KeysCatalogFixtures.keysCreateUsersGpgKeyPayload()));
        HTTP.verifyHeader(POST, "/api/v4/users/3000000000/gpg_keys", "Content-Type", "application/json");
    }

    @Test
    void createUsersGpgKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/users/3000000000/gpg_keys", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabKeysApi, Object> request =
                api -> api.createUsersGpgKey(3_000_000_000L, KeysCatalogFixtures.keysCreateUsersGpgKeyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/users/3000000000/gpg_keys");
    }

    @Test
    void getUsersGpgKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/users/3000000000/gpg_keys/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGpgKey.class, "gpg-key.json")));

        final Optional<GitLabGpgKey> result = call(api -> api.getUsersGpgKey(3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(KeysCatalogFixtures.gpgKey());
        HTTP.verifyRequested(GET, "/api/v4/users/3000000000/gpg_keys/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/users/3000000000/gpg_keys/3000000000");
    }

    @Test
    void getUsersGpgKey_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/users/3000000000/gpg_keys/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabGpgKey> result = call(api -> api.getUsersGpgKey(3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/users/3000000000/gpg_keys/3000000000");
    }

    @Test
    void deleteUsersGpgKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/users/3000000000/gpg_keys/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.deleteUsersGpgKey(3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/users/3000000000/gpg_keys/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/users/3000000000/gpg_keys/3000000000");
    }

    @Test
    void deleteUsersGpgKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/users/3000000000/gpg_keys/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabKeysApi> request = api -> api.deleteUsersGpgKey(3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/users/3000000000/gpg_keys/3000000000");
    }

    @Test
    void revokeUsersGpgKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/users/3000000000/gpg_keys/3000000000/revoke", GitLabApiStubSupport.noContent());

        run(api -> api.revokeUsersGpgKey(3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(POST, "/api/v4/users/3000000000/gpg_keys/3000000000/revoke");
        HTTP.verifyAbsentBody(POST, "/api/v4/users/3000000000/gpg_keys/3000000000/revoke");
    }

    @Test
    void revokeUsersGpgKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/users/3000000000/gpg_keys/3000000000/revoke", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabKeysApi> request = api -> api.revokeUsersGpgKey(3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/users/3000000000/gpg_keys/3000000000/revoke");
    }

    @Test
    void listUserGpgKeys_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/user/gpg_keys",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGpgKey.class, "gpg-key.json") + "]")
                        .header("Link", "<" + base + "/api/v4/user/gpg_keys?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGpgKey.class, "gpg-key.json") + "]"));

        final List<GitLabGpgKey> items = call(api -> api.listUserGpgKeys().all());

        assertThat(items).containsExactly(KeysCatalogFixtures.gpgKey(), KeysCatalogFixtures.gpgKey());
        HTTP.verifyRequested(GET, "/api/v4/user/gpg_keys", 2);
    }

    @Test
    void createUserGpgKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/user/gpg_keys",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGpgKey.class, "gpg-key.json")));

        final GitLabGpgKey result =
                call(api -> api.createUserGpgKey(KeysCatalogFixtures.keysCreateUserGpgKeyPayload()));

        assertThat(result).isEqualTo(KeysCatalogFixtures.gpgKey());
        HTTP.verifyRequested(POST, "/api/v4/user/gpg_keys");
        HTTP.verifyBody(
                POST,
                "/api/v4/user/gpg_keys",
                GitLabApiStubSupport.json(KeysCatalogFixtures.keysCreateUserGpgKeyPayload()));
        HTTP.verifyHeader(POST, "/api/v4/user/gpg_keys", "Content-Type", "application/json");
    }

    @Test
    void createUserGpgKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/user/gpg_keys", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabKeysApi, Object> request =
                api -> api.createUserGpgKey(KeysCatalogFixtures.keysCreateUserGpgKeyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/user/gpg_keys");
    }

    @Test
    void getUserGpgKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/user/gpg_keys/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGpgKey.class, "gpg-key.json")));

        final Optional<GitLabGpgKey> result = call(api -> api.getUserGpgKey(3_000_000_000L));

        assertThat(result).contains(KeysCatalogFixtures.gpgKey());
        HTTP.verifyRequested(GET, "/api/v4/user/gpg_keys/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/user/gpg_keys/3000000000");
    }

    @Test
    void getUserGpgKey_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/user/gpg_keys/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabGpgKey> result = call(api -> api.getUserGpgKey(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/user/gpg_keys/3000000000");
    }

    @Test
    void deleteUserGpgKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/user/gpg_keys/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.deleteUserGpgKey(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/user/gpg_keys/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/user/gpg_keys/3000000000");
    }

    @Test
    void deleteUserGpgKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/user/gpg_keys/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabKeysApi> request = api -> api.deleteUserGpgKey(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/user/gpg_keys/3000000000");
    }

    @Test
    void revokeUserGpgKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/user/gpg_keys/3000000000/revoke", GitLabApiStubSupport.noContent());

        run(api -> api.revokeUserGpgKey(3_000_000_000L));

        HTTP.verifyRequested(POST, "/api/v4/user/gpg_keys/3000000000/revoke");
        HTTP.verifyAbsentBody(POST, "/api/v4/user/gpg_keys/3000000000/revoke");
    }

    @Test
    void revokeUserGpgKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/user/gpg_keys/3000000000/revoke", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabKeysApi> request = api -> api.revokeUserGpgKey(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/user/gpg_keys/3000000000/revoke");
    }

    @Test
    void getById_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/keys/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabSshKeyWithUser.class, "ssh-key-with-user.json")));

        final Optional<GitLabSshKeyWithUser> result = call(api -> api.getById("group/sub/project"));

        assertThat(result).contains(KeysCatalogFixtures.sshKeyWithUser());
        HTTP.verifyRequested(GET, "/api/v4/keys/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(GET, "/api/v4/keys/group%2Fsub%2Fproject");
    }

    @Test
    void getById_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/keys/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());

        final Optional<GitLabSshKeyWithUser> result = call(api -> api.getById("group/sub/project"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/keys/group%2Fsub%2Fproject");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/keys",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabSshKeyWithUser.class, "ssh-key-with-user.json")));

        final GitLabSshKeyWithUser result = call(api -> api.get(GitLabKeysGetFilter.of("fingerprint")));

        assertThat(result).isEqualTo(KeysCatalogFixtures.sshKeyWithUser());
        HTTP.verifyRequested(GET, "/api/v4/keys");
        HTTP.verifyQueryParam(GET, "/api/v4/keys", "fingerprint", "fingerprint");
        HTTP.verifyAbsentBody(GET, "/api/v4/keys");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/keys", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabKeysApi, Object> request = api -> api.get(GitLabKeysGetFilter.of("fingerprint"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/keys");
    }
}
