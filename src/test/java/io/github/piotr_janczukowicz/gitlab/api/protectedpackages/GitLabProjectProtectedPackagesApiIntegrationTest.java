package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectProtectedPackagesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectProtectedPackagesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectProtectedPackagesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectProtectedPackagesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectProtectedPackagesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabProjectPackagesProtectionRule.class, "project-packages-protection-rule.json")
                        + "]"));

        final List<GitLabProjectPackagesProtectionRule> result = call(api -> api.list("group/sub/project"));

        assertThat(result).containsExactly(ProtectedPackagesCatalogFixtures.projectPackagesProtectionRule());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabProjectPackagesProtectionRule.class, "project-packages-protection-rule.json")));

        final GitLabProjectPackagesProtectionRule result = call(api -> api.create(
                "group/sub/project", ProtectedPackagesCatalogFixtures.projectProtectedPackagesCreatePayload()));

        assertThat(result).isEqualTo(ProtectedPackagesCatalogFixtures.projectPackagesProtectionRule());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules",
                GitLabApiStubSupport.json(ProtectedPackagesCatalogFixtures.projectProtectedPackagesCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules",
                "Content-Type",
                "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectProtectedPackagesApi, Object> request = api -> api.create(
                "group/sub/project", ProtectedPackagesCatalogFixtures.projectProtectedPackagesCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabProjectPackagesProtectionRule.class, "project-packages-protection-rule.json")));

        final GitLabProjectPackagesProtectionRule result = call(api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                ProtectedPackagesCatalogFixtures.projectProtectedPackagesUpdatePayload()));

        assertThat(result).isEqualTo(ProtectedPackagesCatalogFixtures.projectPackagesProtectionRule());
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules/3000000000",
                GitLabApiStubSupport.json(ProtectedPackagesCatalogFixtures.projectProtectedPackagesUpdatePayload()));
        HTTP.verifyHeader(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectProtectedPackagesApi, Object> request = api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                ProtectedPackagesCatalogFixtures.projectProtectedPackagesUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabProjectPackagesProtectionRule.class, "project-packages-protection-rule.json")));

        final GitLabProjectPackagesProtectionRule result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(ProtectedPackagesCatalogFixtures.projectPackagesProtectionRule());
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectProtectedPackagesApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectProtectedPackagesApi> request =
                api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/packages/protection/rules/3000000000");
    }
}
