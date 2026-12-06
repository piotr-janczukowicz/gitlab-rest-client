package io.github.piotr_janczukowicz.gitlab.api.todos;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabTodo;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabTodosApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabTodosApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabTodosApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabTodosApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabTodosApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/todos",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabTodo.class, "todo.json") + "]")
                        .header("Link", "<" + base + "/api/v4/todos?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabTodo.class, "todo.json") + "]"));

        final List<GitLabTodo> items = call(api -> api.list().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.todo(), CommonCatalogFixtures.todo());
        HTTP.verifyRequested(GET, "/api/v4/todos", 2);
    }

    @Test
    void markAsDoneById_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/todos/3000000000/mark_as_done",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabTodo.class, "todo.json")));

        final GitLabTodo result = call(api -> api.markAsDoneById(3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.todo());
        HTTP.verifyRequested(POST, "/api/v4/todos/3000000000/mark_as_done");
        HTTP.verifyAbsentBody(POST, "/api/v4/todos/3000000000/mark_as_done");
    }

    @Test
    void markAsDoneById_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/todos/3000000000/mark_as_done", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabTodosApi, Object> request = api -> api.markAsDoneById(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/todos/3000000000/mark_as_done");
    }

    @Test
    void markAsDone_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/todos/mark_as_done", GitLabApiStubSupport.noContent());

        run(GitLabTodosApi::markAsDone);

        HTTP.verifyRequested(POST, "/api/v4/todos/mark_as_done");
        HTTP.verifyAbsentBody(POST, "/api/v4/todos/mark_as_done");
    }

    @Test
    void markAsDone_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/todos/mark_as_done", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabTodosApi> request = GitLabTodosApi::markAsDone;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/todos/mark_as_done");
    }
}
