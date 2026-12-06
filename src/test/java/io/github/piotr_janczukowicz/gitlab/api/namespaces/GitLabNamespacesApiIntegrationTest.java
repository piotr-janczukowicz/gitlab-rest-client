package io.github.piotr_janczukowicz.gitlab.api.namespaces;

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
class GitLabNamespacesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabNamespacesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabNamespacesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabNamespacesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabNamespacesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNamespace.class, "namespace.json")));

        final Optional<GitLabNamespace> result = call(api -> api.get("group/sub/project"));

        assertThat(result).contains(NamespacesCatalogFixtures.namespace());
        HTTP.verifyRequested(GET, "/api/v4/namespaces/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(GET, "/api/v4/namespaces/group%2Fsub%2Fproject");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/namespaces/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());

        final Optional<GitLabNamespace> result = call(api -> api.get("group/sub/project"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/namespaces/group%2Fsub%2Fproject");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNamespace.class, "namespace.json")));

        final GitLabNamespace result =
                call(api -> api.update("group/sub/project", NamespacesCatalogFixtures.namespacesUpdatePayload()));

        assertThat(result).isEqualTo(NamespacesCatalogFixtures.namespace());
        HTTP.verifyRequested(PUT, "/api/v4/namespaces/group%2Fsub%2Fproject");
        HTTP.verifyBody(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject",
                GitLabApiStubSupport.json(NamespacesCatalogFixtures.namespacesUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/namespaces/group%2Fsub%2Fproject", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/namespaces/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabNamespacesApi, Object> request =
                api -> api.update("group/sub/project", NamespacesCatalogFixtures.namespacesUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/namespaces/group%2Fsub%2Fproject");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNamespace.class, "namespace.json")));

        final GitLabNamespace result = call(api -> api.update("group/sub/project"));

        assertThat(result).isEqualTo(NamespacesCatalogFixtures.namespace());
        HTTP.verifyRequested(PUT, "/api/v4/namespaces/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(PUT, "/api/v4/namespaces/group%2Fsub%2Fproject");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/namespaces/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabNamespacesApi, Object> request = api -> api.update("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/namespaces/group%2Fsub%2Fproject");
    }

    @Test
    void getGitlabSubscription_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/gitlab_subscription",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabSubscription.class, "subscription.json")));

        final Optional<GitLabSubscription> result = call(api -> api.getGitlabSubscription("group/sub/project"));

        assertThat(result).contains(NamespacesCatalogFixtures.subscription());
        HTTP.verifyRequested(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/gitlab_subscription");
        HTTP.verifyAbsentBody(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/gitlab_subscription");
    }

    @Test
    void getGitlabSubscription_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/gitlab_subscription", GitLabApiStubSupport.notFound());

        final Optional<GitLabSubscription> result = call(api -> api.getGitlabSubscription("group/sub/project"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/gitlab_subscription");
    }

    @Test
    void createStorageLimitExclusion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/storage/limit_exclusion",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabNamespaceStorageLimitExclusion.class, "namespace-storage-limit-exclusion.json")));

        final GitLabNamespaceStorageLimitExclusion result = call(api -> api.createStorageLimitExclusion(
                "group/sub/project", NamespacesCatalogFixtures.namespacesCreateStorageLimitExclusionPayload()));

        assertThat(result).isEqualTo(NamespacesCatalogFixtures.namespaceStorageLimitExclusion());
        HTTP.verifyRequested(POST, "/api/v4/namespaces/group%2Fsub%2Fproject/storage/limit_exclusion");
        HTTP.verifyBody(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/storage/limit_exclusion",
                GitLabApiStubSupport.json(NamespacesCatalogFixtures.namespacesCreateStorageLimitExclusionPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/storage/limit_exclusion",
                "Content-Type",
                "application/json");
    }

    @Test
    void createStorageLimitExclusion_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/storage/limit_exclusion",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabNamespacesApi, Object> request = api -> api.createStorageLimitExclusion(
                "group/sub/project", NamespacesCatalogFixtures.namespacesCreateStorageLimitExclusionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/namespaces/group%2Fsub%2Fproject/storage/limit_exclusion");
    }

    @Test
    void deleteStorageLimitExclusion_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/namespaces/group%2Fsub%2Fproject/storage/limit_exclusion",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteStorageLimitExclusion("group/sub/project"));

        HTTP.verifyRequested(DELETE, "/api/v4/namespaces/group%2Fsub%2Fproject/storage/limit_exclusion");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/namespaces/group%2Fsub%2Fproject/storage/limit_exclusion");
    }

    @Test
    void deleteStorageLimitExclusion_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/namespaces/group%2Fsub%2Fproject/storage/limit_exclusion",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabNamespacesApi> request = api -> api.deleteStorageLimitExclusion("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/namespaces/group%2Fsub%2Fproject/storage/limit_exclusion");
    }

    @Test
    void listStorageLimitExclusions_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/namespaces/storage/limit_exclusions",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabNamespaceStorageLimitExclusion.class,
                                        "namespace-storage-limit-exclusion.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/namespaces/storage/limit_exclusions?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabNamespaceStorageLimitExclusion.class, "namespace-storage-limit-exclusion.json")
                        + "]"));

        final List<GitLabNamespaceStorageLimitExclusion> items =
                call(api -> api.listStorageLimitExclusions().all());

        assertThat(items)
                .containsExactly(
                        NamespacesCatalogFixtures.namespaceStorageLimitExclusion(),
                        NamespacesCatalogFixtures.namespaceStorageLimitExclusion());
        HTTP.verifyRequested(GET, "/api/v4/namespaces/storage/limit_exclusions", 2);
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/namespaces",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNamespace.class, "namespace.json") + "]")
                        .header("Link", "<" + base + "/api/v4/namespaces?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNamespace.class, "namespace.json") + "]"));

        final List<GitLabNamespace> items = call(api -> api.list().all());

        assertThat(items).containsExactly(NamespacesCatalogFixtures.namespace(), NamespacesCatalogFixtures.namespace());
        HTTP.verifyRequested(GET, "/api/v4/namespaces", 2);
    }

    @Test
    void getExists_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/exists",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabNamespaceExistence.class, "namespace-existence.json")));

        final Optional<GitLabNamespaceExistence> result = call(api -> api.getExists("group/sub/project"));

        assertThat(result).contains(NamespacesCatalogFixtures.namespaceExistence());
        HTTP.verifyRequested(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/exists");
        HTTP.verifyNoQueryParam(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/exists", "parent_id");
        HTTP.verifyAbsentBody(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/exists");
    }

    @Test
    void getExists_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/exists", GitLabApiStubSupport.notFound());

        final Optional<GitLabNamespaceExistence> result = call(api -> api.getExists("group/sub/project"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/exists");
    }
}
