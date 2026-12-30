package io.github.piotr_janczukowicz.gitlab.api.organizations;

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
import io.github.piotr_janczukowicz.http.MultipartFormData;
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
class GitLabOrganizationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabOrganizationsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabOrganizationsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabOrganizationsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabOrganizationsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/organizations",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabOrganization.class, "organization.json")));

        final GitLabOrganization result =
                call(api -> api.create(OrganizationsCatalogFixtures.organizationsCreatePayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organization());
        HTTP.verifyRequested(POST, "/api/v4/organizations");
        HTTP.verifyBody(
                POST,
                "/api/v4/organizations",
                GitLabApiStubSupport.json(OrganizationsCatalogFixtures.organizationsCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/organizations", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/organizations", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabOrganizationsApi, Object> request =
                api -> api.create(OrganizationsCatalogFixtures.organizationsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/organizations");
    }

    @Test
    void createWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/organizations",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabOrganization.class, "organization.json")));

        final GitLabOrganization result = call(api ->
                api.create(MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organization());
        HTTP.verifyRequested(POST, "/api/v4/organizations");
    }

    @Test
    void createWithForm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/organizations", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabOrganizationsApi, Object> request = api ->
                api.create(MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/organizations");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/organizations/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.delete(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/organizations/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/organizations/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/organizations/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabOrganizationsApi> request = api -> api.delete(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/organizations/3000000000");
    }

    @Test
    void restore_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/organizations/3000000000/restore",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabOrganization.class, "organization.json")));

        final GitLabOrganization result = call(api -> api.restore(3_000_000_000L));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organization());
        HTTP.verifyRequested(POST, "/api/v4/organizations/3000000000/restore");
        HTTP.verifyAbsentBody(POST, "/api/v4/organizations/3000000000/restore");
    }

    @Test
    void restore_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/organizations/3000000000/restore", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabOrganizationsApi, Object> request = api -> api.restore(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/organizations/3000000000/restore");
    }

    @Test
    void createTransferUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/organizations/3000000000/transfer_users", GitLabApiStubSupport.noContent());

        run(api -> api.createTransferUser(
                3_000_000_000L, OrganizationsCatalogFixtures.organizationsCreateTransferUserPayload()));

        HTTP.verifyRequested(POST, "/api/v4/organizations/3000000000/transfer_users");
        HTTP.verifyBody(
                POST,
                "/api/v4/organizations/3000000000/transfer_users",
                GitLabApiStubSupport.json(OrganizationsCatalogFixtures.organizationsCreateTransferUserPayload()));
        HTTP.verifyHeader(POST, "/api/v4/organizations/3000000000/transfer_users", "Content-Type", "application/json");
    }

    @Test
    void createTransferUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/organizations/3000000000/transfer_users", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabOrganizationsApi> request = api -> api.createTransferUser(
                3_000_000_000L, OrganizationsCatalogFixtures.organizationsCreateTransferUserPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/organizations/3000000000/transfer_users");
    }

    @Test
    void listUsers_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/organizations/3000000000/users",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabOrganizationUser.class, "organization-user.json") + "]")
                        .header("Link", "<" + base + "/api/v4/organizations/3000000000/users?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabOrganizationUser.class, "organization-user.json") + "]"));

        final List<GitLabOrganizationUser> items =
                call(api -> api.listUsers(3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        OrganizationsCatalogFixtures.organizationUser(),
                        OrganizationsCatalogFixtures.organizationUser());
        HTTP.verifyRequested(GET, "/api/v4/organizations/3000000000/users", 2);
    }

    @Test
    void createUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/organizations/3000000000/users",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabOrganizationUser.class, "organization-user.json")));

        final GitLabOrganizationUser result = call(
                api -> api.createUser(3_000_000_000L, OrganizationsCatalogFixtures.organizationsCreateUserPayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationUser());
        HTTP.verifyRequested(POST, "/api/v4/organizations/3000000000/users");
        HTTP.verifyBody(
                POST,
                "/api/v4/organizations/3000000000/users",
                GitLabApiStubSupport.json(OrganizationsCatalogFixtures.organizationsCreateUserPayload()));
        HTTP.verifyHeader(POST, "/api/v4/organizations/3000000000/users", "Content-Type", "application/json");
    }

    @Test
    void createUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/organizations/3000000000/users", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabOrganizationsApi, Object> request =
                api -> api.createUser(3_000_000_000L, OrganizationsCatalogFixtures.organizationsCreateUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/organizations/3000000000/users");
    }

    @Test
    void createUserWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/organizations/3000000000/users",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabOrganizationUser.class, "organization-user.json")));

        final GitLabOrganizationUser result = call(api -> api.createUser(3_000_000_000L));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationUser());
        HTTP.verifyRequested(POST, "/api/v4/organizations/3000000000/users");
        HTTP.verifyAbsentBody(POST, "/api/v4/organizations/3000000000/users");
    }

    @Test
    void createUserWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/organizations/3000000000/users", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabOrganizationsApi, Object> request = api -> api.createUser(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/organizations/3000000000/users");
    }

    @Test
    void getUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/organizations/3000000000/users/user_id",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabOrganizationUser.class, "organization-user.json")));

        final Optional<GitLabOrganizationUser> result = call(api -> api.getUser(3_000_000_000L, "user_id"));

        assertThat(result).contains(OrganizationsCatalogFixtures.organizationUser());
        HTTP.verifyRequested(GET, "/api/v4/organizations/3000000000/users/user_id");
        HTTP.verifyAbsentBody(GET, "/api/v4/organizations/3000000000/users/user_id");
    }

    @Test
    void getUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/organizations/3000000000/users/user_id", GitLabApiStubSupport.notFound());

        final Optional<GitLabOrganizationUser> result = call(api -> api.getUser(3_000_000_000L, "user_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/organizations/3000000000/users/user_id");
    }

    @Test
    void updateUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/organizations/3000000000/users/user_id",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabOrganizationUser.class, "organization-user.json")));

        final GitLabOrganizationUser result = call(api -> api.updateUser(
                3_000_000_000L, "user_id", OrganizationsCatalogFixtures.organizationsUpdateUserPayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationUser());
        HTTP.verifyRequested(PUT, "/api/v4/organizations/3000000000/users/user_id");
        HTTP.verifyBody(
                PUT,
                "/api/v4/organizations/3000000000/users/user_id",
                GitLabApiStubSupport.json(OrganizationsCatalogFixtures.organizationsUpdateUserPayload()));
        HTTP.verifyHeader(PUT, "/api/v4/organizations/3000000000/users/user_id", "Content-Type", "application/json");
    }

    @Test
    void updateUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/organizations/3000000000/users/user_id", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabOrganizationsApi, Object> request = api -> api.updateUser(
                3_000_000_000L, "user_id", OrganizationsCatalogFixtures.organizationsUpdateUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/organizations/3000000000/users/user_id");
    }

    @Test
    void deleteUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/organizations/3000000000/users/user_id", GitLabApiStubSupport.noContent());

        run(api -> api.deleteUser(3_000_000_000L, "user_id"));

        HTTP.verifyRequested(DELETE, "/api/v4/organizations/3000000000/users/user_id");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/organizations/3000000000/users/user_id");
    }

    @Test
    void deleteUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/organizations/3000000000/users/user_id", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabOrganizationsApi> request = api -> api.deleteUser(3_000_000_000L, "user_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/organizations/3000000000/users/user_id");
    }
}
