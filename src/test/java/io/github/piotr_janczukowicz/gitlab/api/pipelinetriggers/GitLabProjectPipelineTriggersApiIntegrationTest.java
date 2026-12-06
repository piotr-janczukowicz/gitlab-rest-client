package io.github.piotr_janczukowicz.gitlab.api.pipelinetriggers;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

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
class GitLabProjectPipelineTriggersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectPipelineTriggersApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectPipelineTriggersApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectPipelineTriggersApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectPipelineTriggersApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/triggers",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabTrigger.class, "trigger.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/triggers?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabTrigger.class, "trigger.json") + "]"));

        final List<GitLabTrigger> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(PipelineTriggersCatalogFixtures.trigger(), PipelineTriggersCatalogFixtures.trigger());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/triggers", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/triggers",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabTrigger.class, "trigger.json")));

        final GitLabTrigger result = call(api -> api.create(
                "group/sub/project", PipelineTriggersCatalogFixtures.projectPipelineTriggersCreatePayload()));

        assertThat(result).isEqualTo(PipelineTriggersCatalogFixtures.trigger());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/triggers");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/triggers",
                GitLabApiStubSupport.json(PipelineTriggersCatalogFixtures.projectPipelineTriggersCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/projects/group%2Fsub%2Fproject/triggers", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/triggers", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPipelineTriggersApi, Object> request = api ->
                api.create("group/sub/project", PipelineTriggersCatalogFixtures.projectPipelineTriggersCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/triggers");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabTrigger.class, "trigger.json")));

        final Optional<GitLabTrigger> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(PipelineTriggersCatalogFixtures.trigger());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabTrigger> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabTrigger.class, "trigger.json")));

        final GitLabTrigger result = call(api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                PipelineTriggersCatalogFixtures.projectPipelineTriggersUpdatePayload()));

        assertThat(result).isEqualTo(PipelineTriggersCatalogFixtures.trigger());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000",
                GitLabApiStubSupport.json(PipelineTriggersCatalogFixtures.projectPipelineTriggersUpdatePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPipelineTriggersApi, Object> request = api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                PipelineTriggersCatalogFixtures.projectPipelineTriggersUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabTrigger.class, "trigger.json")));

        final GitLabTrigger result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(PipelineTriggersCatalogFixtures.trigger());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPipelineTriggersApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPipelineTriggersApi> request =
                api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/triggers/3000000000");
    }
}
