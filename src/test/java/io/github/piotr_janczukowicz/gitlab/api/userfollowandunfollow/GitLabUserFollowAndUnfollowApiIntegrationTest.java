package io.github.piotr_janczukowicz.gitlab.api.userfollowandunfollow;

import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabUserFollowAndUnfollowApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabUserFollowAndUnfollowApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabUserFollowAndUnfollowApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void createFollow_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/users/3000000000/follow",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabUserBasic.class, "user-basic.json")));

        final GitLabUserBasic result = call(api -> api.createFollow(3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.userBasic());
        HTTP.verifyRequested(POST, "/api/v4/users/3000000000/follow");
        HTTP.verifyAbsentBody(POST, "/api/v4/users/3000000000/follow");
    }

    @Test
    void createFollow_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/users/3000000000/follow", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabUserFollowAndUnfollowApi, Object> request = api -> api.createFollow(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/users/3000000000/follow");
    }

    @Test
    void createUnfollow_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/users/3000000000/unfollow",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabUserBasic.class, "user-basic.json")));

        final GitLabUserBasic result = call(api -> api.createUnfollow(3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.userBasic());
        HTTP.verifyRequested(POST, "/api/v4/users/3000000000/unfollow");
        HTTP.verifyAbsentBody(POST, "/api/v4/users/3000000000/unfollow");
    }

    @Test
    void createUnfollow_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/users/3000000000/unfollow", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabUserFollowAndUnfollowApi, Object> request = api -> api.createUnfollow(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/users/3000000000/unfollow");
    }
}
