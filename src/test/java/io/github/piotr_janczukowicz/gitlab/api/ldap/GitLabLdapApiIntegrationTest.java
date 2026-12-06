package io.github.piotr_janczukowicz.gitlab.api.ldap;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabLdapApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabLdapApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabLdapApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ldap/groups",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabLdapGroup.class, "ldap-group.json") + "]"));

        final List<GitLabLdapGroup> result = call(GitLabLdapApi::list);

        assertThat(result).containsExactly(LdapCatalogFixtures.ldapGroup());
        HTTP.verifyRequested(GET, "/api/v4/ldap/groups");
        HTTP.verifyNoQueryParam(GET, "/api/v4/ldap/groups", "search");
        HTTP.verifyAbsentBody(GET, "/api/v4/ldap/groups");
    }

    @Test
    void listByProvider_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ldap/provider/groups",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabLdapGroup.class, "ldap-group.json") + "]"));

        final List<GitLabLdapGroup> result = call(api -> api.listByProvider("provider"));

        assertThat(result).containsExactly(LdapCatalogFixtures.ldapGroup());
        HTTP.verifyRequested(GET, "/api/v4/ldap/provider/groups");
        HTTP.verifyNoQueryParam(GET, "/api/v4/ldap/provider/groups", "search");
        HTTP.verifyAbsentBody(GET, "/api/v4/ldap/provider/groups");
    }
}
