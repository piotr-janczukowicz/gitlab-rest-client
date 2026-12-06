package io.github.piotr_janczukowicz.gitlab.api.containerregistry;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabContainerRegistryRepository;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabContainerRegistryTag;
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
class GitLabProjectContainerRegistryApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectContainerRegistryApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectContainerRegistryApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectContainerRegistryApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectContainerRegistryApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabContainerRegistryRepository.class, "container-registry-repository.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabContainerRegistryRepository.class, "container-registry-repository.json")
                        + "]"));

        final List<GitLabContainerRegistryRepository> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.containerRegistryRepository(),
                        CommonCatalogFixtures.containerRegistryRepository());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories", 2);
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectContainerRegistryApi> request =
                api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000");
    }

    @Test
    void listTags_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabContainerRegistryTag.class, "container-registry-tag.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabContainerRegistryTag.class, "container-registry-tag.json") + "]"));

        final List<GitLabContainerRegistryTag> items =
                call(api -> api.listTags("group/sub/project", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.containerRegistryTag(), CommonCatalogFixtures.containerRegistryTag());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags", 2);
    }

    @Test
    void deleteTag_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteTag("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags");
        HTTP.verifyNoQueryParam(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags",
                "name_regex_delete");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags", "name_regex");
        HTTP.verifyNoQueryParam(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags",
                "name_regex_keep");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags", "keep_n");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags", "older_than");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags");
    }

    @Test
    void deleteTag_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectContainerRegistryApi> request =
                api -> api.deleteTag("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags");
    }

    @Test
    void getTag_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags/tag_name",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabContainerRegistryTagDetails.class, "container-registry-tag-details.json")));

        final Optional<GitLabContainerRegistryTagDetails> result =
                call(api -> api.getTag("group/sub/project", 3_000_000_000L, "tag_name"));

        assertThat(result).contains(ContainerRegistryCatalogFixtures.containerRegistryTagDetails());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags/tag_name");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags/tag_name");
    }

    @Test
    void getTag_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags/tag_name",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabContainerRegistryTagDetails> result =
                call(api -> api.getTag("group/sub/project", 3_000_000_000L, "tag_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags/tag_name");
    }

    @Test
    void deleteTagByTagName_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags/tag_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteTagByTagName("group/sub/project", 3_000_000_000L, "tag_name"));

        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags/tag_name");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags/tag_name");
    }

    @Test
    void deleteTagByTagName_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags/tag_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectContainerRegistryApi> request =
                api -> api.deleteTagByTagName("group/sub/project", 3_000_000_000L, "tag_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/registry/repositories/3000000000/tags/tag_name");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/registry/repositories/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabContainerRegistryRepository.class, "container-registry-repository.json")));

        final Optional<GitLabContainerRegistryRepository> result = call(api -> api.get("group/sub/project"));

        assertThat(result).contains(CommonCatalogFixtures.containerRegistryRepository());
        HTTP.verifyRequested(GET, "/api/v4/registry/repositories/group%2Fsub%2Fproject");
        HTTP.verifyNoQueryParam(GET, "/api/v4/registry/repositories/group%2Fsub%2Fproject", "tags");
        HTTP.verifyNoQueryParam(GET, "/api/v4/registry/repositories/group%2Fsub%2Fproject", "tags_count");
        HTTP.verifyNoQueryParam(GET, "/api/v4/registry/repositories/group%2Fsub%2Fproject", "size");
        HTTP.verifyAbsentBody(GET, "/api/v4/registry/repositories/group%2Fsub%2Fproject");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/registry/repositories/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());

        final Optional<GitLabContainerRegistryRepository> result = call(api -> api.get("group/sub/project"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/registry/repositories/group%2Fsub%2Fproject");
    }

    @Test
    void createContainerRegistryEventEvent_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/container_registry_event/events", GitLabApiStubSupport.noContent());

        run(GitLabProjectContainerRegistryApi::createContainerRegistryEventEvent);

        HTTP.verifyRequested(POST, "/api/v4/container_registry_event/events");
        HTTP.verifyAbsentBody(POST, "/api/v4/container_registry_event/events");
    }

    @Test
    void createContainerRegistryEventEvent_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/container_registry_event/events", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectContainerRegistryApi> request =
                GitLabProjectContainerRegistryApi::createContainerRegistryEventEvent;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/container_registry_event/events");
    }
}
