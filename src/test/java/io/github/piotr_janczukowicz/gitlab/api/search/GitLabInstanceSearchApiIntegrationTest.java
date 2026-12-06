package io.github.piotr_janczukowicz.gitlab.api.search;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabInstanceSearchListItem;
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
class GitLabInstanceSearchApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabInstanceSearchApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabInstanceSearchApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/search",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabInstanceSearchListItem.class, "instance-search-list-item.json")
                                + "]")
                        .header("Link", "<" + base + "/api/v4/search?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabInstanceSearchListItem.class, "instance-search-list-item.json")
                                + "]"));

        final List<GitLabInstanceSearchListItem> items = call(
                api -> api.list(GitLabInstanceSearchListFilter.of("search", GitLabInstanceSearchListScope.WIKI_BLOBS))
                        .all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.instanceSearchListItem(), CommonCatalogFixtures.instanceSearchListItem());
        HTTP.verifyRequested(GET, "/api/v4/search", 2);
    }
}
