package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedEnvironment;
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
class GitLabProjectProtectedEnvironmentsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectProtectedEnvironmentsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectProtectedEnvironmentsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectProtectedEnvironmentsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectProtectedEnvironmentsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_environments",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabProtectedEnvironment.class, "protected-environment.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/protected_environments?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabProtectedEnvironment.class, "protected-environment.json") + "]"));

        final List<GitLabProtectedEnvironment> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.protectedEnvironment(), CommonCatalogFixtures.protectedEnvironment());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/protected_environments", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_environments",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProtectedEnvironment.class, "protected-environment.json")));

        final GitLabProtectedEnvironment result = call(api -> api.create(
                "group/sub/project", ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.protectedEnvironment());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/protected_environments");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_environments",
                GitLabApiStubSupport.json(
                        ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_environments",
                "Content-Type",
                "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/protected_environments", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectProtectedEnvironmentsApi, Object> request = api -> api.create(
                "group/sub/project", ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/protected_environments");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProtectedEnvironment.class, "protected-environment.json")));

        final Optional<GitLabProtectedEnvironment> result = call(api -> api.get("group/sub/project", "name"));

        assertThat(result).contains(CommonCatalogFixtures.protectedEnvironment());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabProtectedEnvironment> result = call(api -> api.get("group/sub/project", "name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProtectedEnvironment.class, "protected-environment.json")));

        final GitLabProtectedEnvironment result = call(api -> api.update(
                "group/sub/project",
                "name",
                ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.protectedEnvironment());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name",
                GitLabApiStubSupport.json(
                        ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectProtectedEnvironmentsApi, Object> request = api -> api.update(
                "group/sub/project",
                "name",
                ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProtectedEnvironment.class, "protected-environment.json")));

        final GitLabProtectedEnvironment result = call(api -> api.update("group/sub/project", "name"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.protectedEnvironment());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectProtectedEnvironmentsApi, Object> request =
                api -> api.update("group/sub/project", "name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", "name"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectProtectedEnvironmentsApi> request =
                api -> api.delete("group/sub/project", "name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/protected_environments/name");
    }
}
