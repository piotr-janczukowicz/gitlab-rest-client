package io.github.piotr_janczukowicz.gitlab.api.invitations;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectInvitationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectInvitationsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectInvitationsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectInvitationsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectInvitationsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/invitations",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabInvitation.class, "invitation.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/invitations?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabInvitation.class, "invitation.json") + "]"));

        final List<GitLabInvitation> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(InvitationsCatalogFixtures.invitation(), InvitationsCatalogFixtures.invitation());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/invitations", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/invitations",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabInvitation.class, "invitation.json")));

        final GitLabInvitation result = call(
                api -> api.create("group/sub/project", InvitationsCatalogFixtures.projectInvitationsCreatePayload()));

        assertThat(result).isEqualTo(InvitationsCatalogFixtures.invitation());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/invitations");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/invitations",
                GitLabApiStubSupport.json(InvitationsCatalogFixtures.projectInvitationsCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/invitations", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/invitations", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectInvitationsApi, Object> request =
                api -> api.create("group/sub/project", InvitationsCatalogFixtures.projectInvitationsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/invitations");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/invitations/email",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabInvitation.class, "invitation.json")));

        final GitLabInvitation result = call(api ->
                api.update("group/sub/project", "email", InvitationsCatalogFixtures.projectInvitationsUpdatePayload()));

        assertThat(result).isEqualTo(InvitationsCatalogFixtures.invitation());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/invitations/email");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/invitations/email",
                GitLabApiStubSupport.json(InvitationsCatalogFixtures.projectInvitationsUpdatePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/invitations/email", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/invitations/email", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectInvitationsApi, Object> request = api ->
                api.update("group/sub/project", "email", InvitationsCatalogFixtures.projectInvitationsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/invitations/email");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/invitations/email",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabInvitation.class, "invitation.json")));

        final GitLabInvitation result = call(api -> api.update("group/sub/project", "email"));

        assertThat(result).isEqualTo(InvitationsCatalogFixtures.invitation());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/invitations/email");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/invitations/email");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/invitations/email", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectInvitationsApi, Object> request = api -> api.update("group/sub/project", "email");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/invitations/email");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/invitations/email", GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", "email"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/invitations/email");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/invitations/email");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/invitations/email", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectInvitationsApi> request = api -> api.delete("group/sub/project", "email");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/invitations/email");
    }
}
