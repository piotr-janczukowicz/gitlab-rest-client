package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestApprovals;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabKeysetRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageNumberRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabProjectMergeRequestApprovalsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectMergeRequestApprovalsApi api() {
        return new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectMergeRequestApprovalsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listMergeRequestsApprovalRules_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.listMergeRequestsApprovalRules("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void listMergeRequestsApprovalRules_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.listMergeRequestsApprovalRules("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listMergeRequestsApprovalRules_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabMergeRequestApprovalRule.class, "merge-request-approval-rule.json")
                                + "]"));

        final GitLabPage<GitLabMergeRequestApprovalRule> page =
                api().listMergeRequestsApprovalRules("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(MergeRequestApprovalsCatalogFixtures.mergeRequestApprovalRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listMergeRequestsApprovalRules_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabMergeRequestApprovalRule.class, "merge-request-approval-rule.json")
                                + "]"));

        final GitLabPage<GitLabMergeRequestApprovalRule> page = api().listMergeRequestsApprovalRules(
                        "group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(MergeRequestApprovalsCatalogFixtures.mergeRequestApprovalRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listMergeRequestsApprovalRules_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectMergeRequestApprovalsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listMergeRequestsApprovalRules("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listMergeRequestsApprovalRules_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectMergeRequestApprovalsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listMergeRequestsApprovalRules("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listMergeRequestsApprovalRules_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectMergeRequestApprovalsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listMergeRequestsApprovalRules(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createMergeRequestsApprovalRule_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createMergeRequestsApprovalRule(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestApprovalsCatalogFixtures
                        .projectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createMergeRequestsApprovalRule_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createMergeRequestsApprovalRule(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestApprovalsCatalogFixtures
                        .projectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createMergeRequestsApprovalRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMergeRequestApprovalRule.class, "merge-request-approval-rule.json")));

        final GitLabMergeRequestApprovalRule result = api().createMergeRequestsApprovalRule(
                        "group/sub/project",
                        3_000_000_000L,
                        MergeRequestApprovalsCatalogFixtures
                                .projectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MergeRequestApprovalsCatalogFixtures.mergeRequestApprovalRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createMergeRequestsApprovalRule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createMergeRequestsApprovalRule(
                        "group/sub/project",
                        3_000_000_000L,
                        MergeRequestApprovalsCatalogFixtures
                                .projectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createMergeRequestsApprovalRule_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectMergeRequestApprovalsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createMergeRequestsApprovalRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectMergeRequestApprovalsApi api = api();
        final GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload payload =
                MergeRequestApprovalsCatalogFixtures
                        .projectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload();

        final Throwable thrown =
                catchThrowable(() -> api.createMergeRequestsApprovalRule(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMergeRequestsApprovalRule_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(
                () -> lowTier.getMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void getMergeRequestsApprovalRule_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(
                () -> lowTier.getMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getMergeRequestsApprovalRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMergeRequestApprovalRule.class, "merge-request-approval-rule.json")));

        final Optional<GitLabMergeRequestApprovalRule> result =
                api().getMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(MergeRequestApprovalsCatalogFixtures.mergeRequestApprovalRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getMergeRequestsApprovalRule_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabMergeRequestApprovalRule> result =
                api().getMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMergeRequestsApprovalRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectMergeRequestApprovalsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getMergeRequestsApprovalRule(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateMergeRequestsApprovalRule_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateMergeRequestsApprovalRule(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                MergeRequestApprovalsCatalogFixtures
                        .projectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void updateMergeRequestsApprovalRule_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateMergeRequestsApprovalRule(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                MergeRequestApprovalsCatalogFixtures
                        .projectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateMergeRequestsApprovalRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMergeRequestApprovalRule.class, "merge-request-approval-rule.json")));

        final GitLabMergeRequestApprovalRule result = api().updateMergeRequestsApprovalRule(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        MergeRequestApprovalsCatalogFixtures
                                .projectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MergeRequestApprovalsCatalogFixtures.mergeRequestApprovalRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateMergeRequestsApprovalRule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateMergeRequestsApprovalRule(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        MergeRequestApprovalsCatalogFixtures
                                .projectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateMergeRequestsApprovalRule_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectMergeRequestApprovalsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateMergeRequestsApprovalRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectMergeRequestApprovalsApi api = api();
        final GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload payload =
                MergeRequestApprovalsCatalogFixtures
                        .projectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload();

        final Throwable thrown = catchThrowable(
                () -> api.updateMergeRequestsApprovalRule(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateMergeRequestsApprovalRuleWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(
                () -> lowTier.updateMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void updateMergeRequestsApprovalRuleWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(
                () -> lowTier.updateMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateMergeRequestsApprovalRuleWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMergeRequestApprovalRule.class, "merge-request-approval-rule.json")));

        final GitLabMergeRequestApprovalRule result =
                api().updateMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MergeRequestApprovalsCatalogFixtures.mergeRequestApprovalRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateMergeRequestsApprovalRuleWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateMergeRequestsApprovalRuleWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectMergeRequestApprovalsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateMergeRequestsApprovalRule(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteMergeRequestsApprovalRule_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(
                () -> lowTier.deleteMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void deleteMergeRequestsApprovalRule_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(
                () -> lowTier.deleteMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteMergeRequestsApprovalRule_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteMergeRequestsApprovalRule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteMergeRequestsApprovalRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectMergeRequestApprovalsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteMergeRequestsApprovalRule(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getApprovals_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getApprovals("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void getApprovals_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getApprovals("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getApprovals_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabApprovalSettings.class, "approval-settings.json")));

        final GitLabApprovalSettings result = api().getApprovals("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MergeRequestApprovalsCatalogFixtures.approvalSettings());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/approvals");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getApprovals_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getApprovals("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getApprovals_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectMergeRequestApprovalsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getApprovals(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createApprovals_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createApprovals(
                "group/sub/project",
                MergeRequestApprovalsCatalogFixtures.projectMergeRequestApprovalsCreateApprovalsPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createApprovals_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createApprovals(
                "group/sub/project",
                MergeRequestApprovalsCatalogFixtures.projectMergeRequestApprovalsCreateApprovalsPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createApprovals_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabApprovalSettings.class, "approval-settings.json")));

        final GitLabApprovalSettings result = api().createApprovals(
                        "group/sub/project",
                        MergeRequestApprovalsCatalogFixtures.projectMergeRequestApprovalsCreateApprovalsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MergeRequestApprovalsCatalogFixtures.approvalSettings());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/approvals");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"approvals_before_merge\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createApprovals_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createApprovals(
                        "group/sub/project",
                        MergeRequestApprovalsCatalogFixtures.projectMergeRequestApprovalsCreateApprovalsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createApprovals_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectMergeRequestApprovalsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createApprovals("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createApprovals_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectMergeRequestApprovalsApi api = api();
        final GitLabProjectMergeRequestApprovalsCreateApprovalsPayload payload =
                MergeRequestApprovalsCatalogFixtures.projectMergeRequestApprovalsCreateApprovalsPayload();

        final Throwable thrown = catchThrowable(() -> api.createApprovals(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createApprovalsWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createApprovals("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createApprovalsWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createApprovals("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createApprovalsWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabApprovalSettings.class, "approval-settings.json")));

        final GitLabApprovalSettings result = api().createApprovals("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MergeRequestApprovalsCatalogFixtures.approvalSettings());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/approvals");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createApprovalsWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createApprovals("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createApprovalsWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectMergeRequestApprovalsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createApprovals(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRequestsApprovals_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabMergeRequestApprovals.class, "merge-request-approvals.json")));

        final Optional<GitLabMergeRequestApprovals> result =
                api().getRequestsApprovals("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.mergeRequestApprovals());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approvals");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRequestsApprovals_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabMergeRequestApprovals> result =
                api().getRequestsApprovals("group/sub/project", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRequestsApprovals_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectMergeRequestApprovalsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRequestsApprovals(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRequestsApprovals_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createRequestsApprovals(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestApprovalsCatalogFixtures.projectMergeRequestApprovalsCreateRequestsApprovalsPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createRequestsApprovals_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectMergeRequestApprovalsApi lowTier =
                new GitLabProjectMergeRequestApprovalsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createRequestsApprovals(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestApprovalsCatalogFixtures.projectMergeRequestApprovalsCreateRequestsApprovalsPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createRequestsApprovals_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabApprovalState.class, "approval-state.json")));

        final GitLabApprovalState result = api().createRequestsApprovals(
                        "group/sub/project",
                        3_000_000_000L,
                        MergeRequestApprovalsCatalogFixtures
                                .projectMergeRequestApprovalsCreateRequestsApprovalsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MergeRequestApprovalsCatalogFixtures.approvalState());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approvals");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"approvals_required\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRequestsApprovals_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRequestsApprovals(
                        "group/sub/project",
                        3_000_000_000L,
                        MergeRequestApprovalsCatalogFixtures
                                .projectMergeRequestApprovalsCreateRequestsApprovalsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createRequestsApprovals_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectMergeRequestApprovalsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createRequestsApprovals("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRequestsApprovals_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectMergeRequestApprovalsApi api = api();
        final GitLabProjectMergeRequestApprovalsCreateRequestsApprovalsPayload payload =
                MergeRequestApprovalsCatalogFixtures.projectMergeRequestApprovalsCreateRequestsApprovalsPayload();

        final Throwable thrown = catchThrowable(() -> api.createRequestsApprovals(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
