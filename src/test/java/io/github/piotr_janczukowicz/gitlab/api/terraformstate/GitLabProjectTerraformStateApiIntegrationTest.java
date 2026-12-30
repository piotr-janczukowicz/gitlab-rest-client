package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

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
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@IntegrationTest
class GitLabProjectTerraformStateApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectTerraformStateApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectTerraformStateApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectTerraformStateApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectTerraformStateApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void getStateVersion_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/versions/3000000000",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getStateVersion("group/sub/project", "name", 3_000_000_000L, out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/versions/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/versions/3000000000");
        HTTP.verifyHeader(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/versions/3000000000",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getStateVersion_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/versions/3000000000",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getStateVersion("group/sub/project", "name", 3_000_000_000L, target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void deleteStateVersion_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/versions/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteStateVersion("group/sub/project", "name", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/versions/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/versions/3000000000");
    }

    @Test
    void deleteStateVersion_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/versions/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectTerraformStateApi> request =
                api -> api.deleteStateVersion("group/sub/project", "name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/versions/3000000000");
    }

    @Test
    void listStateProtectionRules_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabTerraformStateProtectionRule.class, "terraform-state-protection-rule.json")
                        + "]"));

        final List<GitLabTerraformStateProtectionRule> result =
                call(api -> api.listStateProtectionRules("group/sub/project"));

        assertThat(result).containsExactly(TerraformStateCatalogFixtures.terraformStateProtectionRule());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules");
    }

    @Test
    void createStateProtectionRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabTerraformStateProtectionRule.class, "terraform-state-protection-rule.json")));

        final GitLabTerraformStateProtectionRule result = call(api -> api.createStateProtectionRule(
                "group/sub/project", TerraformStateCatalogFixtures.projectTerraformStateRuleCreatePayload()));

        assertThat(result).isEqualTo(TerraformStateCatalogFixtures.terraformStateProtectionRule());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules",
                GitLabApiStubSupport.json(TerraformStateCatalogFixtures.projectTerraformStateRuleCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules",
                "Content-Type",
                "application/json");
    }

    @Test
    void createStateProtectionRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectTerraformStateApi, Object> request = api -> api.createStateProtectionRule(
                "group/sub/project", TerraformStateCatalogFixtures.projectTerraformStateRuleCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules");
    }

    @Test
    void updateStateProtectionRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabTerraformStateProtectionRule.class, "terraform-state-protection-rule.json")));

        final GitLabTerraformStateProtectionRule result = call(api -> api.updateStateProtectionRule(
                "group/sub/project",
                3_000_000_000L,
                TerraformStateCatalogFixtures.projectTerraformStateRuleUpdatePayload()));

        assertThat(result).isEqualTo(TerraformStateCatalogFixtures.terraformStateProtectionRule());
        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules/3000000000",
                GitLabApiStubSupport.json(TerraformStateCatalogFixtures.projectTerraformStateRuleUpdatePayload()));
        HTTP.verifyHeader(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateStateProtectionRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectTerraformStateApi, Object> request = api -> api.updateStateProtectionRule(
                "group/sub/project",
                3_000_000_000L,
                TerraformStateCatalogFixtures.projectTerraformStateRuleUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules/3000000000");
    }

    @Test
    void updateStateProtectionRuleWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabTerraformStateProtectionRule.class, "terraform-state-protection-rule.json")));

        final GitLabTerraformStateProtectionRule result =
                call(api -> api.updateStateProtectionRule("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(TerraformStateCatalogFixtures.terraformStateProtectionRule());
        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules/3000000000");
        HTTP.verifyAbsentBody(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules/3000000000");
    }

    @Test
    void updateStateProtectionRuleWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectTerraformStateApi, Object> request =
                api -> api.updateStateProtectionRule("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules/3000000000");
    }

    @Test
    void deleteStateProtectionRule_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteStateProtectionRule("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules/3000000000");
    }

    @Test
    void deleteStateProtectionRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectTerraformStateApi> request =
                api -> api.deleteStateProtectionRule("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state_protection_rules/3000000000");
    }

    @Test
    void callState_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name", GitLabApiStubSupport.noContent());

        run(api -> api.callState("group/sub/project", "name"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name", "ID");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name");
    }

    @Test
    void callState_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectTerraformStateApi> request = api -> api.callState("group/sub/project", "name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name");
    }

    @Test
    void createState_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name", GitLabApiStubSupport.noContent());

        run(api -> api.createState(
                "group/sub/project",
                "name",
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name");
    }

    @Test
    void createState_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectTerraformStateApi> request = api -> api.createState(
                "group/sub/project",
                "name",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name");
    }

    @Test
    void deleteState_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteState("group/sub/project", "name"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name");
    }

    @Test
    void deleteState_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectTerraformStateApi> request = api -> api.deleteState("group/sub/project", "name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name");
    }

    @Test
    void authorizeState_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeState("group/sub/project", "name"));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/authorize");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/authorize");
    }

    @Test
    void authorizeState_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectTerraformStateApi> request =
                api -> api.authorizeState("group/sub/project", "name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/authorize");
    }

    @Test
    void createStateLock_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/lock",
                GitLabApiStubSupport.noContent());

        run(api -> api.createStateLock(
                "group/sub/project",
                "name",
                TerraformStateCatalogFixtures.projectTerraformStateCreateStateLockPayload()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/lock");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/lock",
                GitLabApiStubSupport.json(TerraformStateCatalogFixtures.projectTerraformStateCreateStateLockPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/lock",
                "Content-Type",
                "application/json");
    }

    @Test
    void createStateLock_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/lock",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectTerraformStateApi> request = api -> api.createStateLock(
                "group/sub/project",
                "name",
                TerraformStateCatalogFixtures.projectTerraformStateCreateStateLockPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/lock");
    }

    @Test
    void deleteStateLock_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/lock",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteStateLock("group/sub/project", "name"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/lock");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/lock", "ID");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/lock");
    }

    @Test
    void deleteStateLock_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/lock",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectTerraformStateApi> request =
                api -> api.deleteStateLock("group/sub/project", "name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/terraform/state/name/lock");
    }
}
