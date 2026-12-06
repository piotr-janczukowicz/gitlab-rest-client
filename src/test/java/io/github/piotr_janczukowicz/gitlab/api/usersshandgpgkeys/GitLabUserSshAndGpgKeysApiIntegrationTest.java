package io.github.piotr_janczukowicz.gitlab.api.usersshandgpgkeys;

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
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabUserSshAndGpgKeysApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabUserSshAndGpgKeysApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabUserSshAndGpgKeysApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/user/keys",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabSshKey.class, "ssh-key.json") + "]")
                        .header("Link", "<" + base + "/api/v4/user/keys?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabSshKey.class, "ssh-key.json") + "]"));

        final List<GitLabSshKey> items = call(api -> api.list().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.sshKey(), CommonCatalogFixtures.sshKey());
        HTTP.verifyRequested(GET, "/api/v4/user/keys", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/user/keys",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabSshKey.class, "ssh-key.json")));

        final GitLabSshKey result =
                call(api -> api.create(UserSshAndGpgKeysCatalogFixtures.userSshAndGpgKeysCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.sshKey());
        HTTP.verifyRequested(POST, "/api/v4/user/keys");
        HTTP.verifyBody(
                POST,
                "/api/v4/user/keys",
                GitLabApiStubSupport.json(UserSshAndGpgKeysCatalogFixtures.userSshAndGpgKeysCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/user/keys", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/user/keys", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabUserSshAndGpgKeysApi, Object> request =
                api -> api.create(UserSshAndGpgKeysCatalogFixtures.userSshAndGpgKeysCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/user/keys");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/user/keys/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabSshKey.class, "ssh-key.json")));

        final Optional<GitLabSshKey> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.sshKey());
        HTTP.verifyRequested(GET, "/api/v4/user/keys/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/user/keys/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/user/keys/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabSshKey> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/user/keys/3000000000");
    }

    @Test
    void delete_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/user/keys/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabSshKey.class, "ssh-key.json")));

        final Optional<GitLabSshKey> result = call(api -> api.delete(3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.sshKey());
        HTTP.verifyRequested(DELETE, "/api/v4/user/keys/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/user/keys/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/user/keys/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabUserSshAndGpgKeysApi, Object> request = api -> api.delete(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/user/keys/3000000000");
    }

    @Test
    void delete_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/user/keys/3000000000", GitLabApiStubSupport.noContent());

        final Optional<GitLabSshKey> result = call(api -> api.delete(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/user/keys/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/user/keys/3000000000");
    }
}
