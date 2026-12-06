package io.github.piotr_janczukowicz.gitlab.api.projectmilestones;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBurndownEvent;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssueBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMilestone;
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
class GitLabProjectMilestonesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectMilestonesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectMilestonesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectMilestonesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectMilestonesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/milestones",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabMilestone.class, "milestone.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/milestones?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabMilestone.class, "milestone.json") + "]"));

        final List<GitLabMilestone> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.milestone(), CommonCatalogFixtures.milestone());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/milestones", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/milestones",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMilestone.class, "milestone.json")));

        final GitLabMilestone result = call(api ->
                api.create("group/sub/project", ProjectMilestonesCatalogFixtures.projectMilestonesCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.milestone());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/milestones");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/milestones",
                GitLabApiStubSupport.json(ProjectMilestonesCatalogFixtures.projectMilestonesCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/milestones", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/milestones", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMilestonesApi, Object> request = api ->
                api.create("group/sub/project", ProjectMilestonesCatalogFixtures.projectMilestonesCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/milestones");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMilestone.class, "milestone.json")));

        final Optional<GitLabMilestone> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.milestone());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabMilestone> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMilestone.class, "milestone.json")));

        final GitLabMilestone result = call(api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                ProjectMilestonesCatalogFixtures.projectMilestonesUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.milestone());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000",
                GitLabApiStubSupport.json(ProjectMilestonesCatalogFixtures.projectMilestonesUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMilestonesApi, Object> request = api -> api.update(
                "group/sub/project", 3_000_000_000L, ProjectMilestonesCatalogFixtures.projectMilestonesUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMilestone.class, "milestone.json")));

        final GitLabMilestone result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.milestone());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMilestonesApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectMilestonesApi> request = api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000");
    }

    @Test
    void listIssues_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000/issues",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabIssueBasic.class, "issue-basic.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000/issues?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabIssueBasic.class, "issue-basic.json") + "]"));

        final List<GitLabIssueBasic> items =
                call(api -> api.listIssues("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.issueBasic(), CommonCatalogFixtures.issueBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000/issues", 2);
    }

    @Test
    void listMergeRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000/merge_requests",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000/merge_requests?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final List<GitLabMergeRequestBasic> items = call(api ->
                api.listMergeRequests("group/sub/project", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.mergeRequestBasic(), CommonCatalogFixtures.mergeRequestBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000/merge_requests", 2);
    }

    @Test
    void promote_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000/promote",
                GitLabApiStubSupport.noContent());

        run(api -> api.promote("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000/promote");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000/promote");
    }

    @Test
    void promote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000/promote",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectMilestonesApi> request = api -> api.promote("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000/promote");
    }

    @Test
    void listBurndownEvents_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000/burndown_events",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabBurndownEvent.class, "burndown-event.json") + "]"));

        final List<GitLabBurndownEvent> result =
                call(api -> api.listBurndownEvents("group/sub/project", 3_000_000_000L));

        assertThat(result).containsExactly(CommonCatalogFixtures.burndownEvent());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000/burndown_events");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/milestones/3000000000/burndown_events");
    }
}
