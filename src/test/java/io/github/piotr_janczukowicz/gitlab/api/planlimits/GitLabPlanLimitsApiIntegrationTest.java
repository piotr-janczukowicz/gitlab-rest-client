package io.github.piotr_janczukowicz.gitlab.api.planlimits;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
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
class GitLabPlanLimitsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabPlanLimitsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabPlanLimitsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/application/plan_limits",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabPlanLimit.class, "plan-limit.json")));

        final GitLabPlanLimit result = call(GitLabPlanLimitsApi::get);

        assertThat(result).isEqualTo(PlanLimitsCatalogFixtures.planLimit());
        HTTP.verifyRequested(GET, "/api/v4/application/plan_limits");
        HTTP.verifyNoQueryParam(GET, "/api/v4/application/plan_limits", "plan_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/application/plan_limits");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/application/plan_limits", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabPlanLimitsApi, Object> request = GitLabPlanLimitsApi::get;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/application/plan_limits");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/application/plan_limits",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabPlanLimit.class, "plan-limit.json")));

        final GitLabPlanLimit result = call(api -> api.update(PlanLimitsCatalogFixtures.planLimitsUpdatePayload()));

        assertThat(result).isEqualTo(PlanLimitsCatalogFixtures.planLimit());
        HTTP.verifyRequested(PUT, "/api/v4/application/plan_limits");
        HTTP.verifyBody(
                PUT,
                "/api/v4/application/plan_limits",
                GitLabApiStubSupport.json(PlanLimitsCatalogFixtures.planLimitsUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/application/plan_limits", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/application/plan_limits", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabPlanLimitsApi, Object> request =
                api -> api.update(PlanLimitsCatalogFixtures.planLimitsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/application/plan_limits");
    }
}
