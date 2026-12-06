package io.github.piotr_janczukowicz.gitlab.api.avatar;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabAvatarApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabAvatarApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabAvatarApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void avatarUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/user/avatar",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAvatar.class, "avatar.json")));

        final GitLabAvatar result = call(api -> api.avatarUser(
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(AvatarCatalogFixtures.avatar());
        HTTP.verifyRequested(PUT, "/api/v4/user/avatar");
    }

    @Test
    void avatarUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/user/avatar", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabAvatarApi, Object> request = api -> api.avatarUser(
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/user/avatar");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/avatar",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAvatar.class, "avatar.json")));

        final GitLabAvatar result = call(api -> api.get(GitLabAvatarGetFilter.of("email")));

        assertThat(result).isEqualTo(AvatarCatalogFixtures.avatar());
        HTTP.verifyRequested(GET, "/api/v4/avatar");
        HTTP.verifyQueryParam(GET, "/api/v4/avatar", "email", "email");
        HTTP.verifyNoQueryParam(GET, "/api/v4/avatar", "size");
        HTTP.verifyAbsentBody(GET, "/api/v4/avatar");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/avatar", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabAvatarApi, Object> request = api -> api.get(GitLabAvatarGetFilter.of("email"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/avatar");
    }
}
