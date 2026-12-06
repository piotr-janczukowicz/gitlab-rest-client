package io.github.piotr_janczukowicz.gitlab.api.scim;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIdentityDetail;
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
class GitLabGroupScimApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupScimApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupScimApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/scim/identities",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabIdentityDetail.class, "identity-detail.json") + "]"));

        final List<GitLabIdentityDetail> result = call(api -> api.list("group/sub/project"));

        assertThat(result).containsExactly(CommonCatalogFixtures.identityDetail());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/scim/identities");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/scim/identities");
    }
}
