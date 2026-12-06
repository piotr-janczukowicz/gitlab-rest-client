package io.github.piotr_janczukowicz.gitlab.api.saml;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIdentityDetail;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabSamlGroupLink;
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
class GitLabGroupSamlApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupSamlApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupSamlApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabGroupSamlApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabGroupSamlApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listLinks_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabSamlGroupLink.class, "saml-group-link.json") + "]"));

        final List<GitLabSamlGroupLink> result = call(api -> api.listLinks("group/sub/project"));

        assertThat(result).containsExactly(CommonCatalogFixtures.samlGroupLink());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabSamlGroupLink.class, "saml-group-link.json")));

        final GitLabSamlGroupLink result =
                call(api -> api.create("group/sub/project", SamlCatalogFixtures.groupSamlCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.samlGroupLink());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links",
                GitLabApiStubSupport.json(SamlCatalogFixtures.groupSamlCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupSamlApi, Object> request =
                api -> api.create("group/sub/project", SamlCatalogFixtures.groupSamlCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links/saml_group_name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabSamlGroupLink.class, "saml-group-link.json")));

        final Optional<GitLabSamlGroupLink> result = call(api -> api.get("group/sub/project", "saml_group_name"));

        assertThat(result).contains(CommonCatalogFixtures.samlGroupLink());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links/saml_group_name");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links/saml_group_name", "provider");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links/saml_group_name");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links/saml_group_name",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabSamlGroupLink> result = call(api -> api.get("group/sub/project", "saml_group_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links/saml_group_name");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links/saml_group_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", "saml_group_name"));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links/saml_group_name");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links/saml_group_name", "provider");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links/saml_group_name");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links/saml_group_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupSamlApi> request = api -> api.delete("group/sub/project", "saml_group_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/saml_group_links/saml_group_name");
    }

    @Test
    void listIdentities_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/saml/identities",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabIdentityDetail.class, "identity-detail.json") + "]"));

        final List<GitLabIdentityDetail> result = call(api -> api.listIdentities("group/sub/project"));

        assertThat(result).containsExactly(CommonCatalogFixtures.identityDetail());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/saml/identities");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/saml/identities");
    }
}
