package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWebHookLog;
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
class GitLabProjectWebhooksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectWebhooksApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectWebhooksApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectWebhooksApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectWebhooksApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void updateUrlVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/url_variables/key",
                GitLabApiStubSupport.noContent());

        run(api -> api.updateUrlVariable(
                "group/sub/project",
                3_000_000_000L,
                "key",
                ProjectWebhooksCatalogFixtures.projectWebhooksUpdateUrlVariablePayload()));

        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/url_variables/key");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/url_variables/key",
                GitLabApiStubSupport.json(ProjectWebhooksCatalogFixtures.projectWebhooksUpdateUrlVariablePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/url_variables/key",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateUrlVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/url_variables/key",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectWebhooksApi> request = api -> api.updateUrlVariable(
                "group/sub/project",
                3_000_000_000L,
                "key",
                ProjectWebhooksCatalogFixtures.projectWebhooksUpdateUrlVariablePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/url_variables/key");
    }

    @Test
    void deleteUrlVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/url_variables/key",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteUrlVariable("group/sub/project", 3_000_000_000L, "key"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/url_variables/key");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/url_variables/key");
    }

    @Test
    void deleteUrlVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/url_variables/key",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectWebhooksApi> request =
                api -> api.deleteUrlVariable("group/sub/project", 3_000_000_000L, "key");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/url_variables/key");
    }

    @Test
    void updateCustomHeader_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/custom_headers/key",
                GitLabApiStubSupport.noContent());

        run(api -> api.updateCustomHeader(
                "group/sub/project",
                3_000_000_000L,
                "key",
                ProjectWebhooksCatalogFixtures.projectWebhooksUpdateCustomHeaderPayload()));

        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/custom_headers/key");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/custom_headers/key",
                GitLabApiStubSupport.json(ProjectWebhooksCatalogFixtures.projectWebhooksUpdateCustomHeaderPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/custom_headers/key",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateCustomHeader_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/custom_headers/key",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectWebhooksApi> request = api -> api.updateCustomHeader(
                "group/sub/project",
                3_000_000_000L,
                "key",
                ProjectWebhooksCatalogFixtures.projectWebhooksUpdateCustomHeaderPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/custom_headers/key");
    }

    @Test
    void deleteCustomHeader_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/custom_headers/key",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteCustomHeader("group/sub/project", 3_000_000_000L, "key"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/custom_headers/key");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/custom_headers/key");
    }

    @Test
    void deleteCustomHeader_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/custom_headers/key",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectWebhooksApi> request =
                api -> api.deleteCustomHeader("group/sub/project", 3_000_000_000L, "key");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/custom_headers/key");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabProjectHook.class, "project-hook.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/hooks?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabProjectHook.class, "project-hook.json") + "]"));

        final List<GitLabProjectHook> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        ProjectWebhooksCatalogFixtures.projectHook(), ProjectWebhooksCatalogFixtures.projectHook());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/hooks", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectHook.class, "project-hook.json")));

        final GitLabProjectHook result = call(
                api -> api.create("group/sub/project", ProjectWebhooksCatalogFixtures.projectWebhooksCreatePayload()));

        assertThat(result).isEqualTo(ProjectWebhooksCatalogFixtures.projectHook());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/hooks");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks",
                GitLabApiStubSupport.json(ProjectWebhooksCatalogFixtures.projectWebhooksCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/projects/group%2Fsub%2Fproject/hooks", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/hooks", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWebhooksApi, Object> request =
                api -> api.create("group/sub/project", ProjectWebhooksCatalogFixtures.projectWebhooksCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/hooks");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectHook.class, "project-hook.json")));

        final Optional<GitLabProjectHook> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(ProjectWebhooksCatalogFixtures.projectHook());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabProjectHook> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectHook.class, "project-hook.json")));

        final GitLabProjectHook result = call(api -> api.update(
                "group/sub/project", 3_000_000_000L, ProjectWebhooksCatalogFixtures.projectWebhooksUpdatePayload()));

        assertThat(result).isEqualTo(ProjectWebhooksCatalogFixtures.projectHook());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000",
                GitLabApiStubSupport.json(ProjectWebhooksCatalogFixtures.projectWebhooksUpdatePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWebhooksApi, Object> request = api -> api.update(
                "group/sub/project", 3_000_000_000L, ProjectWebhooksCatalogFixtures.projectWebhooksUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectHook.class, "project-hook.json")));

        final GitLabProjectHook result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(ProjectWebhooksCatalogFixtures.projectHook());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWebhooksApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectWebhooksApi> request = api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000");
    }

    @Test
    void listEvents_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/events",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabWebHookLog.class, "web-hook-log.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/events?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabWebHookLog.class, "web-hook-log.json") + "]"));

        final List<GitLabWebHookLog> items =
                call(api -> api.listEvents("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.webHookLog(), CommonCatalogFixtures.webHookLog());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/events", 2);
    }

    @Test
    void createTest_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/test/confidential_issues_events",
                GitLabApiStubSupport.noContent());

        run(api -> api.createTest(
                "group/sub/project",
                3_000_000_000L,
                GitLabProjectWebhooksCreateTestTrigger.CONFIDENTIAL_ISSUES_EVENTS));

        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/test/confidential_issues_events");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/test/confidential_issues_events");
    }

    @Test
    void createTest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/test/confidential_issues_events",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectWebhooksApi> request = api -> api.createTest(
                "group/sub/project", 3_000_000_000L, GitLabProjectWebhooksCreateTestTrigger.CONFIDENTIAL_ISSUES_EVENTS);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/test/confidential_issues_events");
    }

    @Test
    void resendEvent_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/events/3000000000/resend",
                GitLabApiStubSupport.noContent());

        run(api -> api.resendEvent("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/events/3000000000/resend");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/events/3000000000/resend");
    }

    @Test
    void resendEvent_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/events/3000000000/resend",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectWebhooksApi> request =
                api -> api.resendEvent("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/hooks/3000000000/events/3000000000/resend");
    }
}
