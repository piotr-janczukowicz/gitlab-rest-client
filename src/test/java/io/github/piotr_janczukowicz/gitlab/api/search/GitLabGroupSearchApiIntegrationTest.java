package io.github.piotr_janczukowicz.gitlab.api.search;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroupSearchListItem;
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
class GitLabGroupSearchApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupSearchApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupSearchApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/search",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabGroupSearchListItem.class, "group-search-list-item.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/groups/group%2Fsub%2Fproject/search?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabGroupSearchListItem.class, "group-search-list-item.json") + "]"));

        final List<GitLabGroupSearchListItem> items = call(api -> api.list(
                        "group/sub/project",
                        GitLabGroupSearchListFilter.of("search", GitLabGroupSearchListScope.WIKI_BLOBS))
                .all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.groupSearchListItem(), CommonCatalogFixtures.groupSearchListItem());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/search", 2);
    }
}
