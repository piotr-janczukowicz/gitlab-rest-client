package io.github.piotr_janczukowicz.gitlab.api.ldapgrouplinks;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabLdapGroupLink;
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
class GitLabGroupLdapGroupLinksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupLdapGroupLinksApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupLdapGroupLinksApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabGroupLdapGroupLinksApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabGroupLdapGroupLinksApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabLdapGroupLink.class, "ldap-group-link.json") + "]"));

        final List<GitLabLdapGroupLink> result = call(api -> api.list("group/sub/project"));

        assertThat(result).containsExactly(CommonCatalogFixtures.ldapGroupLink());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabLdapGroupLink.class, "ldap-group-link.json")));

        final GitLabLdapGroupLink result = call(api ->
                api.create("group/sub/project", LdapGroupLinksCatalogFixtures.groupLdapGroupLinksCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ldapGroupLink());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links",
                GitLabApiStubSupport.json(LdapGroupLinksCatalogFixtures.groupLdapGroupLinksCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupLdapGroupLinksApi, Object> request = api ->
                api.create("group/sub/project", LdapGroupLinksCatalogFixtures.groupLdapGroupLinksCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links", GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", GitLabGroupLdapGroupLinksDeleteFilter.of("provider")));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links");
        HTTP.verifyQueryParam(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links", "provider", "provider");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links", "cn");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links", "filter");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupLdapGroupLinksApi> request =
                api -> api.delete("group/sub/project", GitLabGroupLdapGroupLinksDeleteFilter.of("provider"));

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links");
    }

    @Test
    void deleteByCn_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links/cn", GitLabApiStubSupport.noContent());

        run(api -> api.deleteByCn("group/sub/project", "cn"));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links/cn");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links/cn");
    }

    @Test
    void deleteByCn_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links/cn", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupLdapGroupLinksApi> request = api -> api.deleteByCn("group/sub/project", "cn");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links/cn");
    }

    @Test
    void deleteByProviderAndCn_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links/provider/cn",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteByProviderAndCn("group/sub/project", "provider", "cn"));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links/provider/cn");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links/provider/cn");
    }

    @Test
    void deleteByProviderAndCn_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links/provider/cn",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupLdapGroupLinksApi> request =
                api -> api.deleteByProviderAndCn("group/sub/project", "provider", "cn");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/ldap_group_links/provider/cn");
    }
}
