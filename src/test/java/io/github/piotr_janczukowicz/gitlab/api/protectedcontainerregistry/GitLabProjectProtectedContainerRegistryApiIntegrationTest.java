package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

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
class GitLabProjectProtectedContainerRegistryApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectProtectedContainerRegistryApi, R> request)
            throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectProtectedContainerRegistryApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectProtectedContainerRegistryApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectProtectedContainerRegistryApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listRegistryProtectionRepositoryRules_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabProjectContainerRegistryProtectionRule.class,
                                "project-container-registry-protection-rule.json")
                        + "]"));

        final List<GitLabProjectContainerRegistryProtectionRule> result =
                call(api -> api.listRegistryProtectionRepositoryRules("group/sub/project"));

        assertThat(result)
                .containsExactly(ProtectedContainerRegistryCatalogFixtures.projectContainerRegistryProtectionRule());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules");
    }

    @Test
    void createRegistryProtectionRepositoryRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabProjectContainerRegistryProtectionRule.class,
                        "project-container-registry-protection-rule.json")));

        final GitLabProjectContainerRegistryProtectionRule result =
                call(api -> api.createRegistryProtectionRepositoryRule(
                        "group/sub/project",
                        ProtectedContainerRegistryCatalogFixtures.containerRegistryRuleCreatePayload()));

        assertThat(result)
                .isEqualTo(ProtectedContainerRegistryCatalogFixtures.projectContainerRegistryProtectionRule());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules",
                GitLabApiStubSupport.json(
                        ProtectedContainerRegistryCatalogFixtures.containerRegistryRuleCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules",
                "Content-Type",
                "application/json");
    }

    @Test
    void createRegistryProtectionRepositoryRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectProtectedContainerRegistryApi, Object> request =
                api -> api.createRegistryProtectionRepositoryRule(
                        "group/sub/project",
                        ProtectedContainerRegistryCatalogFixtures.containerRegistryRuleCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules");
    }

    @Test
    void updateRegistryProtectionRepositoryRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabProjectContainerRegistryProtectionRule.class,
                        "project-container-registry-protection-rule.json")));

        final GitLabProjectContainerRegistryProtectionRule result =
                call(api -> api.updateRegistryProtectionRepositoryRule(
                        "group/sub/project",
                        3_000_000_000L,
                        ProtectedContainerRegistryCatalogFixtures.containerRegistryRuleUpdatePayload()));

        assertThat(result)
                .isEqualTo(ProtectedContainerRegistryCatalogFixtures.projectContainerRegistryProtectionRule());
        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000",
                GitLabApiStubSupport.json(
                        ProtectedContainerRegistryCatalogFixtures.containerRegistryRuleUpdatePayload()));
        HTTP.verifyHeader(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateRegistryProtectionRepositoryRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectProtectedContainerRegistryApi, Object> request =
                api -> api.updateRegistryProtectionRepositoryRule(
                        "group/sub/project",
                        3_000_000_000L,
                        ProtectedContainerRegistryCatalogFixtures.containerRegistryRuleUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000");
    }

    @Test
    void updateRegistryProtectionRepositoryRuleWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabProjectContainerRegistryProtectionRule.class,
                        "project-container-registry-protection-rule.json")));

        final GitLabProjectContainerRegistryProtectionRule result =
                call(api -> api.updateRegistryProtectionRepositoryRule("group/sub/project", 3_000_000_000L));

        assertThat(result)
                .isEqualTo(ProtectedContainerRegistryCatalogFixtures.projectContainerRegistryProtectionRule());
        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000");
        HTTP.verifyAbsentBody(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000");
    }

    @Test
    void updateRegistryProtectionRepositoryRuleWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectProtectedContainerRegistryApi, Object> request =
                api -> api.updateRegistryProtectionRepositoryRule("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000");
    }

    @Test
    void deleteRegistryProtectionRepositoryRule_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteRegistryProtectionRepositoryRule("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000");
    }

    @Test
    void deleteRegistryProtectionRepositoryRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectProtectedContainerRegistryApi> request =
                api -> api.deleteRegistryProtectionRepositoryRule("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000");
    }
}
