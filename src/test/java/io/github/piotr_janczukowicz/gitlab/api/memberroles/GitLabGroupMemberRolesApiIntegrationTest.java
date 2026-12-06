package io.github.piotr_janczukowicz.gitlab.api.memberroles;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMemberRole;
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
class GitLabGroupMemberRolesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupMemberRolesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupMemberRolesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabGroupMemberRolesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabGroupMemberRolesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listGroup_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/member_roles",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMemberRole.class, "member-role.json") + "]"));

        final List<GitLabMemberRole> result = call(api -> api.listGroup("group/sub/project"));

        assertThat(result).containsExactly(CommonCatalogFixtures.memberRole());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/member_roles");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/member_roles");
    }

    @Test
    void createGroup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/member_roles",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMemberRole.class, "member-role.json")));

        final GitLabMemberRole result = call(api ->
                api.createGroup("group/sub/project", MemberRolesCatalogFixtures.groupMemberRolesCreateGroupPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.memberRole());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/member_roles");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/member_roles",
                GitLabApiStubSupport.json(MemberRolesCatalogFixtures.groupMemberRolesCreateGroupPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/member_roles", "Content-Type", "application/json");
    }

    @Test
    void createGroup_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/member_roles", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupMemberRolesApi, Object> request = api ->
                api.createGroup("group/sub/project", MemberRolesCatalogFixtures.groupMemberRolesCreateGroupPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/member_roles");
    }

    @Test
    void deleteGroup_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/member_roles/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteGroup("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/member_roles/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/member_roles/3000000000");
    }

    @Test
    void deleteGroup_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/member_roles/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupMemberRolesApi> request =
                api -> api.deleteGroup("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/member_roles/3000000000");
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/member_roles",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMemberRole.class, "member-role.json") + "]"));

        final List<GitLabMemberRole> result = call(GitLabGroupMemberRolesApi::list);

        assertThat(result).containsExactly(CommonCatalogFixtures.memberRole());
        HTTP.verifyRequested(GET, "/api/v4/member_roles");
        HTTP.verifyAbsentBody(GET, "/api/v4/member_roles");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/member_roles",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMemberRole.class, "member-role.json")));

        final GitLabMemberRole result =
                call(api -> api.create(MemberRolesCatalogFixtures.groupMemberRolesCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.memberRole());
        HTTP.verifyRequested(POST, "/api/v4/member_roles");
        HTTP.verifyBody(
                POST,
                "/api/v4/member_roles",
                GitLabApiStubSupport.json(MemberRolesCatalogFixtures.groupMemberRolesCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/member_roles", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/member_roles", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupMemberRolesApi, Object> request =
                api -> api.create(MemberRolesCatalogFixtures.groupMemberRolesCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/member_roles");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/member_roles/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.delete(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/member_roles/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/member_roles/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/member_roles/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupMemberRolesApi> request = api -> api.delete(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/member_roles/3000000000");
    }

    @Test
    void listAdminMemberRoles_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/admin_member_roles",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMemberRole.class, "member-role.json") + "]"));

        final List<GitLabMemberRole> result = call(GitLabGroupMemberRolesApi::listAdminMemberRoles);

        assertThat(result).containsExactly(CommonCatalogFixtures.memberRole());
        HTTP.verifyRequested(GET, "/api/v4/admin_member_roles");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin_member_roles");
    }

    @Test
    void createAdminMemberRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/admin_member_roles",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMemberRole.class, "member-role.json")));

        final GitLabMemberRole result = call(api ->
                api.createAdminMemberRole(MemberRolesCatalogFixtures.groupMemberRolesCreateAdminMemberRolePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.memberRole());
        HTTP.verifyRequested(POST, "/api/v4/admin_member_roles");
        HTTP.verifyBody(
                POST,
                "/api/v4/admin_member_roles",
                GitLabApiStubSupport.json(MemberRolesCatalogFixtures.groupMemberRolesCreateAdminMemberRolePayload()));
        HTTP.verifyHeader(POST, "/api/v4/admin_member_roles", "Content-Type", "application/json");
    }

    @Test
    void createAdminMemberRole_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/admin_member_roles", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupMemberRolesApi, Object> request = api ->
                api.createAdminMemberRole(MemberRolesCatalogFixtures.groupMemberRolesCreateAdminMemberRolePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/admin_member_roles");
    }

    @Test
    void createAdminMemberRoleWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/admin_member_roles",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMemberRole.class, "member-role.json")));

        final GitLabMemberRole result = call(GitLabGroupMemberRolesApi::createAdminMemberRole);

        assertThat(result).isEqualTo(CommonCatalogFixtures.memberRole());
        HTTP.verifyRequested(POST, "/api/v4/admin_member_roles");
        HTTP.verifyAbsentBody(POST, "/api/v4/admin_member_roles");
    }

    @Test
    void createAdminMemberRoleWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/admin_member_roles", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupMemberRolesApi, Object> request = GitLabGroupMemberRolesApi::createAdminMemberRole;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/admin_member_roles");
    }

    @Test
    void deleteAdminMemberRole_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/admin_member_roles/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.deleteAdminMemberRole(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/admin_member_roles/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/admin_member_roles/3000000000");
    }

    @Test
    void deleteAdminMemberRole_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/admin_member_roles/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupMemberRolesApi> request = api -> api.deleteAdminMemberRole(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/admin_member_roles/3000000000");
    }
}
