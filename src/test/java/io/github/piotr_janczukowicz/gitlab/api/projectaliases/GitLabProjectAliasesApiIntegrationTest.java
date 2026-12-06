package io.github.piotr_janczukowicz.gitlab.api.projectaliases;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
class GitLabProjectAliasesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectAliasesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectAliasesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectAliasesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectAliasesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/project_aliases",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabProjectAlias.class, "project-alias.json") + "]")
                        .header("Link", "<" + base + "/api/v4/project_aliases?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabProjectAlias.class, "project-alias.json") + "]"));

        final List<GitLabProjectAlias> items = call(api -> api.list().all());

        assertThat(items)
                .containsExactly(
                        ProjectAliasesCatalogFixtures.projectAlias(), ProjectAliasesCatalogFixtures.projectAlias());
        HTTP.verifyRequested(GET, "/api/v4/project_aliases", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/project_aliases",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectAlias.class, "project-alias.json")));

        final GitLabProjectAlias result =
                call(api -> api.create(ProjectAliasesCatalogFixtures.projectAliasesCreatePayload()));

        assertThat(result).isEqualTo(ProjectAliasesCatalogFixtures.projectAlias());
        HTTP.verifyRequested(POST, "/api/v4/project_aliases");
        HTTP.verifyBody(
                POST,
                "/api/v4/project_aliases",
                GitLabApiStubSupport.json(ProjectAliasesCatalogFixtures.projectAliasesCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/project_aliases", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/project_aliases", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectAliasesApi, Object> request =
                api -> api.create(ProjectAliasesCatalogFixtures.projectAliasesCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/project_aliases");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/project_aliases/name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectAlias.class, "project-alias.json")));

        final Optional<GitLabProjectAlias> result = call(api -> api.get("name"));

        assertThat(result).contains(ProjectAliasesCatalogFixtures.projectAlias());
        HTTP.verifyRequested(GET, "/api/v4/project_aliases/name");
        HTTP.verifyAbsentBody(GET, "/api/v4/project_aliases/name");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/project_aliases/name", GitLabApiStubSupport.notFound());

        final Optional<GitLabProjectAlias> result = call(api -> api.get("name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/project_aliases/name");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/project_aliases/name", GitLabApiStubSupport.noContent());

        run(api -> api.delete("name"));

        HTTP.verifyRequested(DELETE, "/api/v4/project_aliases/name");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/project_aliases/name");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/project_aliases/name", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectAliasesApi> request = api -> api.delete("name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/project_aliases/name");
    }
}
