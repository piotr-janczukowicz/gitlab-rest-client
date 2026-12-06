package io.github.piotr_janczukowicz.gitlab.api.issuelinks;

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
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectIssueLinksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectIssueLinksApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectIssueLinksApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabRelatedIssue.class, "related-issue.json") + "]"));

        final List<GitLabRelatedIssue> result = call(api -> api.list("group/sub/project", 3_000_000_000L));

        assertThat(result).containsExactly(IssueLinksCatalogFixtures.relatedIssue());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIssueLink.class, "issue-link.json")));

        final GitLabIssueLink result = call(api -> api.create(
                "group/sub/project", 3_000_000_000L, IssueLinksCatalogFixtures.projectIssueLinksCreatePayload()));

        assertThat(result).isEqualTo(IssueLinksCatalogFixtures.issueLink());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links",
                GitLabApiStubSupport.json(IssueLinksCatalogFixtures.projectIssueLinksCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links",
                "Content-Type",
                "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssueLinksApi, Object> request = api -> api.create(
                "group/sub/project", 3_000_000_000L, IssueLinksCatalogFixtures.projectIssueLinksCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links/issue_link_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIssueLink.class, "issue-link.json")));

        final Optional<GitLabIssueLink> result =
                call(api -> api.get("group/sub/project", 3_000_000_000L, "issue_link_id"));

        assertThat(result).contains(IssueLinksCatalogFixtures.issueLink());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links/issue_link_id");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links/issue_link_id");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links/issue_link_id",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabIssueLink> result =
                call(api -> api.get("group/sub/project", 3_000_000_000L, "issue_link_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links/issue_link_id");
    }

    @Test
    void delete_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links/issue_link_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIssueLink.class, "issue-link.json")));

        final Optional<GitLabIssueLink> result =
                call(api -> api.delete("group/sub/project", 3_000_000_000L, "issue_link_id"));

        assertThat(result).contains(IssueLinksCatalogFixtures.issueLink());
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links/issue_link_id");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links/issue_link_id");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links/issue_link_id",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssueLinksApi, Object> request =
                api -> api.delete("group/sub/project", 3_000_000_000L, "issue_link_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links/issue_link_id");
    }

    @Test
    void delete_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links/issue_link_id",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabIssueLink> result =
                call(api -> api.delete("group/sub/project", 3_000_000_000L, "issue_link_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links/issue_link_id");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/links/issue_link_id");
    }
}
