package io.github.piotr_janczukowicz.gitlab.api.rollouts;

import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabRolloutsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabRolloutsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabRolloutsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/rollouts/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCdRollout.class, "cd-rollout.json")));

        final GitLabCdRollout result =
                call(api -> api.create(3_000_000_000L, RolloutsCatalogFixtures.rolloutsCreatePayload()));

        assertThat(result).isEqualTo(RolloutsCatalogFixtures.cdRollout());
        HTTP.verifyRequested(POST, "/api/v4/rollouts/3000000000");
        HTTP.verifyBody(
                POST,
                "/api/v4/rollouts/3000000000",
                GitLabApiStubSupport.json(RolloutsCatalogFixtures.rolloutsCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/rollouts/3000000000", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/rollouts/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabRolloutsApi, Object> request =
                api -> api.create(3_000_000_000L, RolloutsCatalogFixtures.rolloutsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/rollouts/3000000000");
    }

    @Test
    void createWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/rollouts/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCdRollout.class, "cd-rollout.json")));

        final GitLabCdRollout result = call(api -> api.create(3_000_000_000L));

        assertThat(result).isEqualTo(RolloutsCatalogFixtures.cdRollout());
        HTTP.verifyRequested(POST, "/api/v4/rollouts/3000000000");
        HTTP.verifyAbsentBody(POST, "/api/v4/rollouts/3000000000");
    }

    @Test
    void createWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/rollouts/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabRolloutsApi, Object> request = api -> api.create(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/rollouts/3000000000");
    }
}
