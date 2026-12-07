package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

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
class GitLabSystemHooksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabSystemHooksApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabSystemHooksApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabSystemHooksApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabSystemHooksApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void updateUrlVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/api/v4/hooks/3000000000/url_variables/key", GitLabApiStubSupport.noContent());

        run(api -> api.updateUrlVariable(
                3_000_000_000L, "key", SystemHooksCatalogFixtures.systemHooksUpdateUrlVariablePayload()));

        HTTP.verifyRequested(PUT, "/api/v4/hooks/3000000000/url_variables/key");
        HTTP.verifyBody(
                PUT,
                "/api/v4/hooks/3000000000/url_variables/key",
                GitLabApiStubSupport.json(SystemHooksCatalogFixtures.systemHooksUpdateUrlVariablePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/hooks/3000000000/url_variables/key", "Content-Type", "application/json");
    }

    @Test
    void updateUrlVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/hooks/3000000000/url_variables/key", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabSystemHooksApi> request = api -> api.updateUrlVariable(
                3_000_000_000L, "key", SystemHooksCatalogFixtures.systemHooksUpdateUrlVariablePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/hooks/3000000000/url_variables/key");
    }

    @Test
    void deleteUrlVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/hooks/3000000000/url_variables/key", GitLabApiStubSupport.noContent());

        run(api -> api.deleteUrlVariable(3_000_000_000L, "key"));

        HTTP.verifyRequested(DELETE, "/api/v4/hooks/3000000000/url_variables/key");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/hooks/3000000000/url_variables/key");
    }

    @Test
    void deleteUrlVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/hooks/3000000000/url_variables/key", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabSystemHooksApi> request = api -> api.deleteUrlVariable(3_000_000_000L, "key");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/hooks/3000000000/url_variables/key");
    }

    @Test
    void updateCustomHeader_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/api/v4/hooks/3000000000/custom_headers/key", GitLabApiStubSupport.noContent());

        run(api -> api.updateCustomHeader(
                3_000_000_000L, "key", SystemHooksCatalogFixtures.systemHooksUpdateCustomHeaderPayload()));

        HTTP.verifyRequested(PUT, "/api/v4/hooks/3000000000/custom_headers/key");
        HTTP.verifyBody(
                PUT,
                "/api/v4/hooks/3000000000/custom_headers/key",
                GitLabApiStubSupport.json(SystemHooksCatalogFixtures.systemHooksUpdateCustomHeaderPayload()));
        HTTP.verifyHeader(PUT, "/api/v4/hooks/3000000000/custom_headers/key", "Content-Type", "application/json");
    }

    @Test
    void updateCustomHeader_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/hooks/3000000000/custom_headers/key", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabSystemHooksApi> request = api -> api.updateCustomHeader(
                3_000_000_000L, "key", SystemHooksCatalogFixtures.systemHooksUpdateCustomHeaderPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/hooks/3000000000/custom_headers/key");
    }

    @Test
    void deleteCustomHeader_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/hooks/3000000000/custom_headers/key", GitLabApiStubSupport.noContent());

        run(api -> api.deleteCustomHeader(3_000_000_000L, "key"));

        HTTP.verifyRequested(DELETE, "/api/v4/hooks/3000000000/custom_headers/key");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/hooks/3000000000/custom_headers/key");
    }

    @Test
    void deleteCustomHeader_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/hooks/3000000000/custom_headers/key", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabSystemHooksApi> request = api -> api.deleteCustomHeader(3_000_000_000L, "key");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/hooks/3000000000/custom_headers/key");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/hooks",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabSystemHook.class, "system-hook.json") + "]")
                        .header("Link", "<" + base + "/api/v4/hooks?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabSystemHook.class, "system-hook.json") + "]"));

        final List<GitLabSystemHook> items = call(api -> api.list().all());

        assertThat(items)
                .containsExactly(SystemHooksCatalogFixtures.systemHook(), SystemHooksCatalogFixtures.systemHook());
        HTTP.verifyRequested(GET, "/api/v4/hooks", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/hooks",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabSystemHook.class, "system-hook.json")));

        final GitLabSystemHook result = call(api -> api.create(SystemHooksCatalogFixtures.systemHooksCreatePayload()));

        assertThat(result).isEqualTo(SystemHooksCatalogFixtures.systemHook());
        HTTP.verifyRequested(POST, "/api/v4/hooks");
        HTTP.verifyBody(
                POST,
                "/api/v4/hooks",
                GitLabApiStubSupport.json(SystemHooksCatalogFixtures.systemHooksCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/hooks", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/hooks", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabSystemHooksApi, Object> request =
                api -> api.create(SystemHooksCatalogFixtures.systemHooksCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/hooks");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/hooks/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabSystemHook.class, "system-hook.json")));

        final Optional<GitLabSystemHook> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).contains(SystemHooksCatalogFixtures.systemHook());
        HTTP.verifyRequested(GET, "/api/v4/hooks/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/hooks/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/hooks/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabSystemHook> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/hooks/3000000000");
    }

    @Test
    void createByHookId_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/hooks/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.createByHookId(3_000_000_000L));

        HTTP.verifyRequested(POST, "/api/v4/hooks/3000000000");
        HTTP.verifyAbsentBody(POST, "/api/v4/hooks/3000000000");
    }

    @Test
    void createByHookId_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/hooks/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabSystemHooksApi> request = api -> api.createByHookId(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/hooks/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/hooks/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabSystemHook.class, "system-hook.json")));

        final GitLabSystemHook result =
                call(api -> api.update(3_000_000_000L, SystemHooksCatalogFixtures.systemHooksUpdatePayload()));

        assertThat(result).isEqualTo(SystemHooksCatalogFixtures.systemHook());
        HTTP.verifyRequested(PUT, "/api/v4/hooks/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/hooks/3000000000",
                GitLabApiStubSupport.json(SystemHooksCatalogFixtures.systemHooksUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/hooks/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/hooks/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabSystemHooksApi, Object> request =
                api -> api.update(3_000_000_000L, SystemHooksCatalogFixtures.systemHooksUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/hooks/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/hooks/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabSystemHook.class, "system-hook.json")));

        final GitLabSystemHook result = call(api -> api.update(3_000_000_000L));

        assertThat(result).isEqualTo(SystemHooksCatalogFixtures.systemHook());
        HTTP.verifyRequested(PUT, "/api/v4/hooks/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/hooks/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/hooks/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabSystemHooksApi, Object> request = api -> api.update(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/hooks/3000000000");
    }

    @Test
    void delete_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/hooks/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabSystemHook.class, "system-hook.json")));

        final Optional<GitLabSystemHook> result = call(api -> api.delete(3_000_000_000L));

        assertThat(result).contains(SystemHooksCatalogFixtures.systemHook());
        HTTP.verifyRequested(DELETE, "/api/v4/hooks/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/hooks/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/hooks/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabSystemHooksApi, Object> request = api -> api.delete(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/hooks/3000000000");
    }

    @Test
    void delete_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/hooks/3000000000", GitLabApiStubSupport.noContent());

        final Optional<GitLabSystemHook> result = call(api -> api.delete(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/hooks/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/hooks/3000000000");
    }
}
