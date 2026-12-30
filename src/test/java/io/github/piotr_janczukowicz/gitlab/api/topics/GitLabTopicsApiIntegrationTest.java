package io.github.piotr_janczukowicz.gitlab.api.topics;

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
import io.github.piotr_janczukowicz.http.MultipartFormData;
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
class GitLabTopicsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabTopicsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabTopicsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabTopicsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabTopicsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/topics",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabProjectTopic.class, "project-topic.json") + "]")
                        .header("Link", "<" + base + "/api/v4/topics?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabProjectTopic.class, "project-topic.json") + "]"));

        final List<GitLabProjectTopic> items = call(api -> api.list().all());

        assertThat(items).containsExactly(TopicsCatalogFixtures.projectTopic(), TopicsCatalogFixtures.projectTopic());
        HTTP.verifyRequested(GET, "/api/v4/topics", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/topics",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectTopic.class, "project-topic.json")));

        final GitLabProjectTopic result = call(api -> api.create(TopicsCatalogFixtures.topicsCreatePayload()));

        assertThat(result).isEqualTo(TopicsCatalogFixtures.projectTopic());
        HTTP.verifyRequested(POST, "/api/v4/topics");
        HTTP.verifyBody(POST, "/api/v4/topics", GitLabApiStubSupport.json(TopicsCatalogFixtures.topicsCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/topics", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/topics", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabTopicsApi, Object> request =
                api -> api.create(TopicsCatalogFixtures.topicsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/topics");
    }

    @Test
    void createWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/topics",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectTopic.class, "project-topic.json")));

        final GitLabProjectTopic result = call(api ->
                api.create(MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(TopicsCatalogFixtures.projectTopic());
        HTTP.verifyRequested(POST, "/api/v4/topics");
    }

    @Test
    void createWithForm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/topics", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabTopicsApi, Object> request = api ->
                api.create(MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/topics");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/topics/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectTopic.class, "project-topic.json")));

        final Optional<GitLabProjectTopic> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).contains(TopicsCatalogFixtures.projectTopic());
        HTTP.verifyRequested(GET, "/api/v4/topics/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/topics/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/topics/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabProjectTopic> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/topics/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/topics/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectTopic.class, "project-topic.json")));

        final GitLabProjectTopic result =
                call(api -> api.update(3_000_000_000L, TopicsCatalogFixtures.topicsUpdatePayload()));

        assertThat(result).isEqualTo(TopicsCatalogFixtures.projectTopic());
        HTTP.verifyRequested(PUT, "/api/v4/topics/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/topics/3000000000",
                GitLabApiStubSupport.json(TopicsCatalogFixtures.topicsUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/topics/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/topics/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabTopicsApi, Object> request =
                api -> api.update(3_000_000_000L, TopicsCatalogFixtures.topicsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/topics/3000000000");
    }

    @Test
    void updateWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/topics/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectTopic.class, "project-topic.json")));

        final GitLabProjectTopic result = call(api -> api.update(
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(TopicsCatalogFixtures.projectTopic());
        HTTP.verifyRequested(PUT, "/api/v4/topics/3000000000");
    }

    @Test
    void updateWithForm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/topics/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabTopicsApi, Object> request = api -> api.update(
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/topics/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/topics/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectTopic.class, "project-topic.json")));

        final GitLabProjectTopic result = call(api -> api.update(3_000_000_000L));

        assertThat(result).isEqualTo(TopicsCatalogFixtures.projectTopic());
        HTTP.verifyRequested(PUT, "/api/v4/topics/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/topics/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/topics/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabTopicsApi, Object> request = api -> api.update(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/topics/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/topics/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.delete(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/topics/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/topics/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/topics/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabTopicsApi> request = api -> api.delete(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/topics/3000000000");
    }

    @Test
    void merge_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/topics/merge",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectTopic.class, "project-topic.json")));

        final GitLabProjectTopic result = call(api -> api.merge(TopicsCatalogFixtures.topicsMergePayload()));

        assertThat(result).isEqualTo(TopicsCatalogFixtures.projectTopic());
        HTTP.verifyRequested(POST, "/api/v4/topics/merge");
        HTTP.verifyBody(
                POST, "/api/v4/topics/merge", GitLabApiStubSupport.json(TopicsCatalogFixtures.topicsMergePayload()));
        HTTP.verifyHeader(POST, "/api/v4/topics/merge", "Content-Type", "application/json");
    }

    @Test
    void merge_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/topics/merge", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabTopicsApi, Object> request =
                api -> api.merge(TopicsCatalogFixtures.topicsMergePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/topics/merge");
    }
}
