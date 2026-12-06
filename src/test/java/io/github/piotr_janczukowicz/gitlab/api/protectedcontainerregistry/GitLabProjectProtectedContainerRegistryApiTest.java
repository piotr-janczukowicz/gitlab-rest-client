package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabProjectProtectedContainerRegistryApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectProtectedContainerRegistryApi api() {
        return new GitLabProjectProtectedContainerRegistryApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectProtectedContainerRegistryApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listRegistryProtectionRepositoryRules_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabProjectContainerRegistryProtectionRule.class,
                                        "project-container-registry-protection-rule.json")
                                + "]"));

        final List<GitLabProjectContainerRegistryProtectionRule> result =
                api().listRegistryProtectionRepositoryRules("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .containsExactly(
                            ProtectedContainerRegistryCatalogFixtures.projectContainerRegistryProtectionRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRegistryProtectionRepositoryRules_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectProtectedContainerRegistryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRegistryProtectionRepositoryRules(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRegistryProtectionRepositoryRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabProjectContainerRegistryProtectionRule.class,
                                "project-container-registry-protection-rule.json")));

        final GitLabProjectContainerRegistryProtectionRule result = api().createRegistryProtectionRepositoryRule(
                        "group/sub/project",
                        ProtectedContainerRegistryCatalogFixtures.containerRegistryRuleCreatePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(ProtectedContainerRegistryCatalogFixtures.projectContainerRegistryProtectionRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"repository_path_pattern\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRegistryProtectionRepositoryRule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRegistryProtectionRepositoryRule(
                        "group/sub/project",
                        ProtectedContainerRegistryCatalogFixtures.containerRegistryRuleCreatePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createRegistryProtectionRepositoryRule_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectProtectedContainerRegistryApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createRegistryProtectionRepositoryRule("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRegistryProtectionRepositoryRule_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectProtectedContainerRegistryApi api = api();
        final GitLabContainerRegistryRuleCreatePayload payload =
                ProtectedContainerRegistryCatalogFixtures.containerRegistryRuleCreatePayload();

        final Throwable thrown = catchThrowable(() -> api.createRegistryProtectionRepositoryRule(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRegistryProtectionRepositoryRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabProjectContainerRegistryProtectionRule.class,
                                "project-container-registry-protection-rule.json")));

        final GitLabProjectContainerRegistryProtectionRule result = api().updateRegistryProtectionRepositoryRule(
                        "group/sub/project",
                        3_000_000_000L,
                        ProtectedContainerRegistryCatalogFixtures.containerRegistryRuleUpdatePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(ProtectedContainerRegistryCatalogFixtures.projectContainerRegistryProtectionRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PATCH /api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"repository_path_pattern\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRegistryProtectionRepositoryRule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRegistryProtectionRepositoryRule(
                        "group/sub/project",
                        3_000_000_000L,
                        ProtectedContainerRegistryCatalogFixtures.containerRegistryRuleUpdatePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateRegistryProtectionRepositoryRule_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectProtectedContainerRegistryApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateRegistryProtectionRepositoryRule("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRegistryProtectionRepositoryRule_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectProtectedContainerRegistryApi api = api();
        final GitLabContainerRegistryRuleUpdatePayload payload =
                ProtectedContainerRegistryCatalogFixtures.containerRegistryRuleUpdatePayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateRegistryProtectionRepositoryRule(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRegistryProtectionRepositoryRuleWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabProjectContainerRegistryProtectionRule.class,
                                "project-container-registry-protection-rule.json")));

        final GitLabProjectContainerRegistryProtectionRule result =
                api().updateRegistryProtectionRepositoryRule("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(ProtectedContainerRegistryCatalogFixtures.projectContainerRegistryProtectionRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PATCH /api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateRegistryProtectionRepositoryRuleWithoutBody_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateRegistryProtectionRepositoryRule("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRegistryProtectionRepositoryRuleWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectProtectedContainerRegistryApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateRegistryProtectionRepositoryRule(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRegistryProtectionRepositoryRule_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRegistryProtectionRepositoryRule("group/sub/project", 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/registry/protection/repository/rules/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRegistryProtectionRepositoryRule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteRegistryProtectionRepositoryRule("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRegistryProtectionRepositoryRule_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectProtectedContainerRegistryApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteRegistryProtectionRepositoryRule(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
