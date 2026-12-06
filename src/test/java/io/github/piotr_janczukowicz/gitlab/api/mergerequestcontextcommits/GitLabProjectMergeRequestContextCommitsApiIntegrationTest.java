package io.github.piotr_janczukowicz.gitlab.api.mergerequestcontextcommits;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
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
class GitLabProjectMergeRequestContextCommitsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectMergeRequestContextCommitsApi, R> request)
            throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectMergeRequestContextCommitsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectMergeRequestContextCommitsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectMergeRequestContextCommitsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/context_commits",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabCommitWithLink.class, "commit-with-link.json") + "]"));

        final List<GitLabCommitWithLink> result = call(api -> api.list("group/sub/project", 3_000_000_000L));

        assertThat(result).containsExactly(MergeRequestContextCommitsCatalogFixtures.commitWithLink());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/context_commits");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/context_commits");
    }

    @Test
    void create_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/context_commits",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCommit.class, "commit.json") + "]"));

        final List<GitLabCommit> result = call(api -> api.create(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestContextCommitsCatalogFixtures.projectMergeRequestContextCommitsCreatePayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.commit());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/context_commits");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/context_commits",
                GitLabApiStubSupport.json(
                        MergeRequestContextCommitsCatalogFixtures.projectMergeRequestContextCommitsCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/context_commits",
                "Content-Type",
                "application/json");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/context_commits",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete(
                "group/sub/project",
                3_000_000_000L,
                GitLabProjectMergeRequestContextCommitsDeleteFilter.of(List.of("commit"))));

        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/context_commits");
        HTTP.verifyQueryParam(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/context_commits",
                "commits",
                "commit");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/context_commits");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/context_commits",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectMergeRequestContextCommitsApi> request = api -> api.delete(
                "group/sub/project",
                3_000_000_000L,
                GitLabProjectMergeRequestContextCommitsDeleteFilter.of(List.of("commit")));

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/context_commits");
    }
}
