package io.github.piotr_janczukowicz.gitlab.api.jiraforgesubscriptions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicSuccess;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabJiraForgeSubscriptionsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabJiraForgeSubscriptionsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabJiraForgeSubscriptionsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void getSubscriptions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/integrations/jira_forge/subscriptions",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabJiraForgeSubscriptions.class, "jira-forge-subscriptions.json")));

        final GitLabJiraForgeSubscriptions result = call(GitLabJiraForgeSubscriptionsApi::getSubscriptions);

        assertThat(result).isEqualTo(JiraForgeSubscriptionsCatalogFixtures.jiraForgeSubscriptions());
        HTTP.verifyRequested(GET, "/api/v4/integrations/jira_forge/subscriptions");
        HTTP.verifyAbsentBody(GET, "/api/v4/integrations/jira_forge/subscriptions");
    }

    @Test
    void getSubscriptions_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/integrations/jira_forge/subscriptions", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabJiraForgeSubscriptionsApi, Object> request =
                GitLabJiraForgeSubscriptionsApi::getSubscriptions;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/integrations/jira_forge/subscriptions");
    }

    @Test
    void createSubscription_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/integrations/jira_forge/subscriptions",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBasicSuccess.class, "basic-success.json")));

        final GitLabBasicSuccess result = call(api -> api.createSubscription(
                JiraForgeSubscriptionsCatalogFixtures.jiraForgeSubscriptionsCreateSubscriptionPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.basicSuccess());
        HTTP.verifyRequested(POST, "/api/v4/integrations/jira_forge/subscriptions");
        HTTP.verifyBody(
                POST,
                "/api/v4/integrations/jira_forge/subscriptions",
                GitLabApiStubSupport.json(
                        JiraForgeSubscriptionsCatalogFixtures.jiraForgeSubscriptionsCreateSubscriptionPayload()));
        HTTP.verifyHeader(POST, "/api/v4/integrations/jira_forge/subscriptions", "Content-Type", "application/json");
    }

    @Test
    void createSubscription_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/integrations/jira_forge/subscriptions", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabJiraForgeSubscriptionsApi, Object> request = api -> api.createSubscription(
                JiraForgeSubscriptionsCatalogFixtures.jiraForgeSubscriptionsCreateSubscriptionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/integrations/jira_forge/subscriptions");
    }

    @Test
    void deleteSubscription_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/integrations/jira_forge/subscriptions/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBasicSuccess.class, "basic-success.json")));

        final Optional<GitLabBasicSuccess> result = call(api -> api.deleteSubscription(3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.basicSuccess());
        HTTP.verifyRequested(DELETE, "/api/v4/integrations/jira_forge/subscriptions/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/integrations/jira_forge/subscriptions/3000000000");
    }

    @Test
    void deleteSubscription_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/integrations/jira_forge/subscriptions/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabJiraForgeSubscriptionsApi, Object> request =
                api -> api.deleteSubscription(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/integrations/jira_forge/subscriptions/3000000000");
    }

    @Test
    void deleteSubscription_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/integrations/jira_forge/subscriptions/3000000000", GitLabApiStubSupport.noContent());

        final Optional<GitLabBasicSuccess> result = call(api -> api.deleteSubscription(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/integrations/jira_forge/subscriptions/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/integrations/jira_forge/subscriptions/3000000000");
    }
}
