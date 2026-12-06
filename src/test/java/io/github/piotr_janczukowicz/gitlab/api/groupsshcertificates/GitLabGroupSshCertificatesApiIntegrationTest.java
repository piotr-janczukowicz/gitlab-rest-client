package io.github.piotr_janczukowicz.gitlab.api.groupsshcertificates;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabGroupSshCertificatesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupSshCertificatesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupSshCertificatesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabGroupSshCertificatesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabGroupSshCertificatesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/ssh_certificates",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabSshCertificate.class, "ssh-certificate.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/ssh_certificates?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabSshCertificate.class, "ssh-certificate.json") + "]"));

        final List<GitLabSshCertificate> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        GroupSshCertificatesCatalogFixtures.sshCertificate(),
                        GroupSshCertificatesCatalogFixtures.sshCertificate());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/ssh_certificates", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/ssh_certificates",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabSshCertificate.class, "ssh-certificate.json")));

        final GitLabSshCertificate result = call(api -> api.create(
                "group/sub/project", GroupSshCertificatesCatalogFixtures.groupSshCertificatesCreatePayload()));

        assertThat(result).isEqualTo(GroupSshCertificatesCatalogFixtures.sshCertificate());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/ssh_certificates");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/ssh_certificates",
                GitLabApiStubSupport.json(GroupSshCertificatesCatalogFixtures.groupSshCertificatesCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/ssh_certificates", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/ssh_certificates", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupSshCertificatesApi, Object> request = api -> api.create(
                "group/sub/project", GroupSshCertificatesCatalogFixtures.groupSshCertificatesCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/ssh_certificates");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/ssh_certificates/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ssh_certificates/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ssh_certificates/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/ssh_certificates/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupSshCertificatesApi> request =
                api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ssh_certificates/3000000000");
    }
}
