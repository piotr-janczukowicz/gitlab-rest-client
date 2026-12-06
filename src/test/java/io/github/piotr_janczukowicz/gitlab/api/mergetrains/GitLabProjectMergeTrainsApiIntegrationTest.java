package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectMergeTrainsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectMergeTrainsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectMergeTrainsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_trains",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/merge_trains?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json") + "]"));

        final List<GitLabMergeTrainsCar> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        MergeTrainsCatalogFixtures.mergeTrainsCar(), MergeTrainsCatalogFixtures.mergeTrainsCar());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_trains", 2);
    }

    @Test
    void listByTargetBranch_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_trains/target_branch",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/merge_trains/target_branch?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json") + "]"));

        final List<GitLabMergeTrainsCar> items = call(api ->
                api.listByTargetBranch("group/sub/project", "target_branch").all());

        assertThat(items)
                .containsExactly(
                        MergeTrainsCatalogFixtures.mergeTrainsCar(), MergeTrainsCatalogFixtures.mergeTrainsCar());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_trains/target_branch", 2);
    }

    @Test
    void getMergeRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_trains/merge_requests/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json")));

        final Optional<GitLabMergeTrainsCar> result =
                call(api -> api.getMergeRequest("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(MergeTrainsCatalogFixtures.mergeTrainsCar());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_trains/merge_requests/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_trains/merge_requests/3000000000");
    }

    @Test
    void getMergeRequest_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_trains/merge_requests/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabMergeTrainsCar> result =
                call(api -> api.getMergeRequest("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_trains/merge_requests/3000000000");
    }

    @Test
    void createMergeRequest_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_trains/merge_requests/3000000000",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json") + "]"));

        final List<GitLabMergeTrainsCar> result = call(api -> api.createMergeRequest(
                "group/sub/project",
                3_000_000_000L,
                MergeTrainsCatalogFixtures.projectMergeTrainsCreateMergeRequestPayload()));

        assertThat(result).containsExactly(MergeTrainsCatalogFixtures.mergeTrainsCar());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_trains/merge_requests/3000000000");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_trains/merge_requests/3000000000",
                GitLabApiStubSupport.json(MergeTrainsCatalogFixtures.projectMergeTrainsCreateMergeRequestPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_trains/merge_requests/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void createMergeRequestWithoutBody_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_trains/merge_requests/3000000000",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json") + "]"));

        final List<GitLabMergeTrainsCar> result =
                call(api -> api.createMergeRequest("group/sub/project", 3_000_000_000L));

        assertThat(result).containsExactly(MergeTrainsCatalogFixtures.mergeTrainsCar());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_trains/merge_requests/3000000000");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_trains/merge_requests/3000000000");
    }
}
